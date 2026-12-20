package com.example.data

import android.content.Context
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import java.io.File
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONObject

private const val TAG = "ChapterContentRepo"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
  "unavailable",
  "overloaded",
  "high demand",
  "resource exhausted",
  "resource_exhausted",
  "quota",
  "rate limit",
  "too many requests",
  "deadline exceeded",
)

enum class ChapterLanguage(val code: String, val label: String) {
  HINDI("hi", "हिंदी"),
  ENGLISH("en", "English"),
}

sealed interface ChapterLoadResult {
  data class Success(val chapter: Chapter, val fromCache: Boolean) : ChapterLoadResult
  data class Error(val message: String) : ChapterLoadResult
}

class ChapterContentRepository(context: Context) {

  private val cacheDir = File(context.filesDir, "cached_chapters").apply {
    if (!exists()) mkdirs()
  }

  private val chapterSchema = Schema.obj(
    properties = mapOf(
      "summary" to Schema.string(description = "A clear 2-sentence overview of the chapter"),
      "readMinutes" to Schema.integer(description = "Estimated reading time in minutes (5 to 15)"),
      "objectives" to Schema.array(
        items = Schema.string(),
        description = "3 to 4 concise learning objectives",
      ),
      "sections" to Schema.array(
        items = Schema.obj(
          properties = mapOf(
            "heading" to Schema.string(description = "Section heading"),
            "body" to Schema.string(description = "Complete textbook explanation with examples (2-3 rich paragraphs)"),
          ),
        ),
        description = "4 to 5 complete textbook lesson sections covering the entire chapter",
      ),
      "takeaways" to Schema.array(
        items = Schema.string(),
        description = "4 to 5 exam-ready key takeaways",
      ),
      "questions" to Schema.array(
        items = Schema.obj(
          properties = mapOf(
            "type" to Schema.enumeration(
              values = listOf("SHORT", "LONG", "MCQ"),
              description = "Question type",
            ),
            "question" to Schema.string(description = "The question text"),
            "answer" to Schema.string(description = "Complete answer or explanation for MCQ"),
            "marks" to Schema.string(description = "Marks label such as '2 Marks', '5 Marks', or '1 Mark'"),
            "options" to Schema.array(
              items = Schema.string(),
              description = "Exactly 4 options for MCQ; empty array for SHORT/LONG",
            ),
            "correctOptionIndex" to Schema.integer(description = "0..3 index for MCQ; -1 for SHORT/LONG"),
          ),
        ),
        description = "7 questions: 3 SHORT, 2 LONG, and 2 MCQ",
      ),
    ),
  )

  private fun chapterConfig(level: ThinkingLevel) = generationConfig {
    responseMimeType = "application/json"
    responseSchema = chapterSchema
    maxOutputTokens = 8192
    thinkingConfig = thinkingConfig {
      thinkingLevel = level
    }
  }

  private val primaryModel: GenerativeModel by lazy {
    Firebase.ai.generativeModel(
      modelName = "gemini-4-hydrogen",
      generationConfig = chapterConfig(ThinkingLevel.LOW),
    )
  }

  private val fallbackModel: GenerativeModel by lazy {
    Firebase.ai.generativeModel(
      modelName = "gemini-3.5-flash-lite",
      generationConfig = chapterConfig(ThinkingLevel.MINIMAL),
    )
  }

  fun listCachedChapterIds(language: ChapterLanguage): Set<String> {
    val suffix = "_${language.code}.json"
    return cacheDir.listFiles()
      ?.asSequence()
      ?.filter { it.isFile && it.name.endsWith(suffix) }
      ?.map { it.name.removeSuffix(suffix) }
      ?.toSet()
      ?: emptySet()
  }

  fun getCachedChapter(baseChapter: Chapter, language: ChapterLanguage): Chapter? {
    val file = cacheFile(baseChapter.id, language)
    if (!file.exists()) return null
    return runCatching {
      val json = JSONObject(file.readText(Charsets.UTF_8))
      parseChapterJson(baseChapter, json)
    }.onFailure { e ->
      Log.e(TAG, "Failed to read cached chapter ${file.name}", e)
    }.getOrNull()
  }

  suspend fun loadOrGenerateChapter(
    book: Book,
    baseChapter: Chapter,
    classLabel: String,
    subjectName: String,
    language: ChapterLanguage,
    forceRegenerate: Boolean = false,
  ): ChapterLoadResult = withContext(Dispatchers.IO) {
    if (!forceRegenerate) {
      getCachedChapter(baseChapter, language)?.let { cached ->
        return@withContext ChapterLoadResult.Success(cached, fromCache = true)
      }
    }

    val prompt = buildPrompt(
      book = book,
      chapter = baseChapter,
      classLabel = classLabel,
      subjectName = subjectName,
      language = language,
    )

    try {
      val jsonString = runWithFallback { model ->
        val buffer = StringBuilder()
        model.generateContentStream(prompt).collect { chunk ->
          val delta = chunk.text
          if (!delta.isNullOrEmpty()) {
            buffer.append(delta)
          }
        }
        buffer.toString()
      }

      if (jsonString.isBlank()) {
        return@withContext ChapterLoadResult.Error("Model ne khaali uttar diya. Kripya dobara try karein.")
      }

      val json = JSONObject(jsonString)
      val generated = parseChapterJson(baseChapter, json)
      if (generated.sections.isEmpty() || generated.questions.isEmpty()) {
        return@withContext ChapterLoadResult.Error("Chapter adhoora aaya. Kripya Retry karein.")
      }

      cacheFile(baseChapter.id, language).writeText(jsonString, Charsets.UTF_8)
      ChapterLoadResult.Success(generated, fromCache = false)
    } catch (e: TimeoutCancellationException) {
      Log.e(TAG, "Chapter generation timed out for ${baseChapter.id}", e)
      ChapterLoadResult.Error("Internet slow hone se samay samapt ho gaya. Kripya Retry karein.")
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Log.e(TAG, "Chapter generation failed for ${baseChapter.id}", e)
      ChapterLoadResult.Error(
        e.localizedMessage ?: "Chapter load nahi ho saka. Kripya connection check karke Retry karein.",
      )
    }
  }

  private fun cacheFile(chapterId: String, language: ChapterLanguage): File {
    val safeId = chapterId.replace(Regex("[^a-zA-Z0-9_-]"), "_")
    return File(cacheDir, "${safeId}_${language.code}.json")
  }

  private fun buildPrompt(
    book: Book,
    chapter: Chapter,
    classLabel: String,
    subjectName: String,
    language: ChapterLanguage,
  ): String {
    val langInstruction = when (language) {
      ChapterLanguage.HINDI ->
        "Write ALL text (summary, objectives, section headings, section bodies, takeaways, questions, answers, options, marks) in clear, natural, pure Hindi (Devanagari script) suitable for Indian school students and pure Hindi Text-to-Speech narration. For Sanskrit chapters, include key Sanskrit shlokas/terms with clear Hindi meaning. For English chapters, explain the complete story/poem and grammar clearly in Hindi with key English terms in brackets only where essential."
      ChapterLanguage.ENGLISH ->
        "Write ALL text clearly in student-friendly Indian school textbook English (for Hindi/Sanskrit subjects, retain original verses/terms with clear English meanings)."
    }

    return """
You are an expert Indian NCERT textbook author and teacher.
Write a COMPLETE, exam-ready textbook chapter for:
- Class: $classLabel
- Subject: $subjectName
- Book: ${book.title} (${book.subtitle})
- Chapter ${chapter.number}: ${chapter.title}
- Syllabus overview: ${chapter.summary}

Language requirement:
$langInstruction

Content requirements:
1. Provide 3 to 4 crisp learning objectives.
2. Provide 4 to 5 thorough, easy-to-understand textbook sections covering the FULL chapter from introduction to conclusion, with formulas/rules/real-life examples written naturally so they sound great when read aloud by voice.
3. Provide 4 to 5 key takeaways for quick revision.
4. Provide 7 complete Question-Answers:
   - 3 SHORT questions (2 Marks / २ अंक each)
   - 2 LONG questions (5 Marks / ५ अंक each)
   - 2 MCQ questions (1 Mark / १ अंक each) with exactly 4 options and correctOptionIndex in 0..3, plus a clear explanation in "answer".
5. Do NOT include markdown asterisks or decorative emojis inside section bodies so Hindi voice narration reads smoothly.
""".trimIndent()
  }

  private fun parseChapterJson(baseChapter: Chapter, json: JSONObject): Chapter {
    val summary = json.optString("summary", baseChapter.summary).ifBlank { baseChapter.summary }
    val readMinutes = json.optInt("readMinutes", baseChapter.readMinutes).coerceIn(3, 30)
    val objectives = json.optJSONArray("objectives").toStringList()
    val takeaways = json.optJSONArray("takeaways").toStringList()

    val sectionsArr = json.optJSONArray("sections")
    val sections = if (sectionsArr != null) {
      (0 until sectionsArr.length()).mapNotNull { i ->
        val obj = sectionsArr.optJSONObject(i) ?: return@mapNotNull null
        val heading = obj.optString("heading").trim()
        val body = obj.optString("body").trim()
        if (heading.isNotEmpty() && body.isNotEmpty()) ChapterSection(heading, body) else null
      }
    } else {
      emptyList()
    }

    val questionsArr = json.optJSONArray("questions")
    val questions = if (questionsArr != null) {
      (0 until questionsArr.length()).mapNotNull { i ->
        val obj = questionsArr.optJSONObject(i) ?: return@mapNotNull null
        val type = when (obj.optString("type").uppercase()) {
          "LONG" -> QuestionType.LONG
          "MCQ" -> QuestionType.MCQ
          else -> QuestionType.SHORT
        }
        val qText = obj.optString("question").trim()
        val aText = obj.optString("answer").trim()
        if (qText.isEmpty() || aText.isEmpty()) return@mapNotNull null
        val marks = obj.optString("marks").ifBlank {
          when (type) {
            QuestionType.SHORT -> "2 Marks"
            QuestionType.LONG -> "5 Marks"
            QuestionType.MCQ -> "1 Mark"
          }
        }
        val options = if (type == QuestionType.MCQ) obj.optJSONArray("options").toStringList() else emptyList()
        val rawIdx = obj.optInt("correctOptionIndex", -1)
        val correctIdx = if (type == QuestionType.MCQ && rawIdx in options.indices) rawIdx else -1

        QuestionAnswer(
          id = "${baseChapter.id}_ai_q${i + 1}",
          type = type,
          question = qText,
          answer = aText,
          marks = marks,
          options = options,
          correctOptionIndex = correctIdx,
        )
      }
    } else {
      emptyList()
    }

    return baseChapter.copy(
      summary = summary,
      readMinutes = readMinutes,
      objectives = objectives.ifEmpty { listOf(baseChapter.summary) },
      sections = sections,
      takeaways = takeaways,
      questions = questions,
      isFullContentLoaded = sections.isNotEmpty(),
      isGeneratedFromAi = true,
    )
  }

  private fun JSONArray?.toStringList(): List<String> {
    if (this == null) return emptyList()
    return (0 until length()).mapNotNull { idx ->
      optString(idx).trim().takeIf { it.isNotEmpty() }
    }
  }

  private fun isTransientAiFailure(e: Exception): Boolean {
    if (e is RequestTimeoutException || e is QuotaExceededException) return true
    if (e is ServerException) {
      val message = e.message.orEmpty().lowercase()
      if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
        return false
      }
      return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
        TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
    }
    return false
  }

  private suspend fun <T> runWithFallback(block: suspend (GenerativeModel) -> T): T {
    try {
      return withTimeout(PRIMARY_TIMEOUT_MS) { block(primaryModel) }
    } catch (e: TimeoutCancellationException) {
      currentCoroutineContext().ensureActive()
      Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      if (!isTransientAiFailure(e)) throw e
      Log.w(TAG, "Primary model hit transient error; falling back", e)
    }
    return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallbackModel) }
  }
}
