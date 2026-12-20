package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.Book
import com.example.data.Chapter
import com.example.data.ChapterContentRepository
import com.example.data.ChapterLanguage
import com.example.data.ChapterLoadResult
import com.example.data.CurriculumRepository
import com.example.data.QuestionAnswer
import com.example.data.QuestionType
import com.example.data.SchoolClass
import com.example.data.StudyPreferencesRepository
import com.example.data.Subject
import com.example.voice.VoiceItem
import com.example.voice.VoiceQueueMode
import com.example.voice.VoiceReaderManager
import com.example.voice.VoiceUiState
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface AppDestination {
  data object Home : AppDestination
  data class BookDetail(val bookId: String) : AppDestination
  data class ChapterReader(val bookId: String, val chapterId: String) : AppDestination
}

sealed interface ChapterContentState {
  data object Idle : ChapterContentState
  data class Loading(val chapterTitle: String, val language: ChapterLanguage) : ChapterContentState
  data class Ready(val chapter: Chapter, val fromCache: Boolean, val isAiVersion: Boolean) : ChapterContentState
  data class Error(val message: String, val fallbackChapter: Chapter) : ChapterContentState
}

enum class ChapterFilter {
  ALL,
  UNREAD,
  OFFLINE,
  COMPLETED,
  BOOKMARKED,
}

enum class ReaderTab {
  CHAPTER,
  QA,
}

enum class QaFilter {
  ALL,
  SHORT,
  LONG,
  MCQ,
}

data class AppUiState(
  val destination: AppDestination = AppDestination.Home,
  val classes: List<SchoolClass> = emptyList(),
  val availableSubjects: List<Subject> = emptyList(),
  val selectedClassId: String = "class_10",
  val selectedSubjectId: String = CurriculumRepository.ALL_SUBJECTS_ID,
  val matchingBooks: List<Book> = emptyList(),
  val lastReadChapterId: String? = null,
  val bookmarkedChapterIds: Set<String> = emptySet(),
  val completedChapterIds: Set<String> = emptySet(),
  val cachedChapterIds: Set<String> = emptySet(),
  val preferredLanguage: ChapterLanguage = ChapterLanguage.HINDI,
  val chapterContentState: ChapterContentState = ChapterContentState.Idle,
  val useOriginalPreloaded: Boolean = false,
  val chapterSearchQuery: String = "",
  val chapterFilter: ChapterFilter = ChapterFilter.ALL,
  val readerTab: ReaderTab = ReaderTab.CHAPTER,
  val qaFilter: QaFilter = QaFilter.ALL,
  val expandedQaIds: Set<String> = emptySet(),
  val selectedMcqAnswers: Map<String, Int> = emptyMap(),
  val readingFontScale: Float = 1.0f,
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

  val curriculumRepository = CurriculumRepository()
  private val chapterContentRepo = ChapterContentRepository(application)
  private val prefs = StudyPreferencesRepository(application)
  private val voiceManager = VoiceReaderManager(application, prefs.voiceSpeed)

  private var chapterLoadJob: Job? = null

  val voiceState: StateFlow<VoiceUiState> = voiceManager.state

  private val _uiState = MutableStateFlow(initialState())
  val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

  private fun initialState(): AppUiState {
    val savedClassId = prefs.selectedClassId.takeIf { id ->
      curriculumRepository.classes.any { it.id == id }
    } ?: curriculumRepository.classes.last().id
    val availableSubjects = curriculumRepository.subjectsForClass(savedClassId)
    val savedSubjectId = prefs.selectedSubjectId.takeIf { id ->
      id == CurriculumRepository.ALL_SUBJECTS_ID || availableSubjects.any { it.id == id }
    } ?: CurriculumRepository.ALL_SUBJECTS_ID
    val lang = ChapterLanguage.entries.firstOrNull { it.code == prefs.chapterLanguageCode }
      ?: ChapterLanguage.HINDI

    return AppUiState(
      classes = curriculumRepository.classes,
      availableSubjects = availableSubjects,
      selectedClassId = savedClassId,
      selectedSubjectId = savedSubjectId,
      matchingBooks = curriculumRepository.booksFor(savedClassId, savedSubjectId),
      lastReadChapterId = prefs.lastReadChapterId,
      bookmarkedChapterIds = prefs.getBookmarkedChapters(),
      completedChapterIds = prefs.getCompletedChapters(),
      cachedChapterIds = chapterContentRepo.listCachedChapterIds(lang),
      preferredLanguage = lang,
      readingFontScale = prefs.readingFontScale,
    )
  }

  fun selectClass(classId: String) {
    val subjectsForClass = curriculumRepository.subjectsForClass(classId)
    val nextSubjectId = _uiState.value.selectedSubjectId.takeIf { id ->
      id == CurriculumRepository.ALL_SUBJECTS_ID || subjectsForClass.any { it.id == id }
    } ?: CurriculumRepository.ALL_SUBJECTS_ID

    prefs.selectedClassId = classId
    prefs.selectedSubjectId = nextSubjectId

    _uiState.update {
      it.copy(
        selectedClassId = classId,
        availableSubjects = subjectsForClass,
        selectedSubjectId = nextSubjectId,
        matchingBooks = curriculumRepository.booksFor(classId, nextSubjectId),
      )
    }
  }

  fun selectSubject(subjectId: String) {
    prefs.selectedSubjectId = subjectId
    _uiState.update {
      it.copy(
        selectedSubjectId = subjectId,
        matchingBooks = curriculumRepository.booksFor(it.selectedClassId, subjectId),
      )
    }
  }

  fun openBook(bookId: String) {
    voiceManager.stop()
    chapterLoadJob?.cancel()
    val lang = _uiState.value.preferredLanguage
    _uiState.update {
      it.copy(
        destination = AppDestination.BookDetail(bookId),
        chapterSearchQuery = "",
        chapterFilter = ChapterFilter.ALL,
        cachedChapterIds = chapterContentRepo.listCachedChapterIds(lang),
      )
    }
  }

  fun openChapter(bookId: String, chapterId: String, initialTab: ReaderTab = ReaderTab.CHAPTER) {
    voiceManager.stop()
    chapterLoadJob?.cancel()
    prefs.lastReadChapterId = chapterId

    val found = curriculumRepository.findChapter(chapterId) ?: return
    val (book, baseChapter) = found
    val lang = _uiState.value.preferredLanguage

    _uiState.update {
      it.copy(
        destination = AppDestination.ChapterReader(bookId, chapterId),
        lastReadChapterId = chapterId,
        readerTab = initialTab,
        qaFilter = QaFilter.ALL,
        expandedQaIds = emptySet(),
        useOriginalPreloaded = baseChapter.isFullContentLoaded,
      )
    }

    if (baseChapter.isFullContentLoaded) {
      val defaultExpanded = baseChapter.questions
        .firstOrNull { it.type != QuestionType.MCQ }
        ?.let { setOf(it.id) }
        ?: emptySet()
      _uiState.update {
        it.copy(
          chapterContentState = ChapterContentState.Ready(
            chapter = baseChapter,
            fromCache = true,
            isAiVersion = false,
          ),
          expandedQaIds = defaultExpanded,
        )
      }
    } else {
      loadAiChapter(book, baseChapter, lang, forceRegenerate = false)
    }
  }

  fun switchChapterLanguage(language: ChapterLanguage) {
    val dest = _uiState.value.destination as? AppDestination.ChapterReader
    prefs.chapterLanguageCode = language.code
    _uiState.update {
      it.copy(
        preferredLanguage = language,
        cachedChapterIds = chapterContentRepo.listCachedChapterIds(language),
      )
    }

    if (dest == null) return
    val (book, baseChapter) = curriculumRepository.findChapter(dest.chapterId) ?: return
    voiceManager.stop()
    _uiState.update { it.copy(useOriginalPreloaded = false) }
    loadAiChapter(book, baseChapter, language, forceRegenerate = false)
  }

  fun showOriginalPreloadedChapter() {
    val dest = _uiState.value.destination as? AppDestination.ChapterReader ?: return
    val (_, baseChapter) = curriculumRepository.findChapter(dest.chapterId) ?: return
    if (!baseChapter.isFullContentLoaded) return
    chapterLoadJob?.cancel()
    voiceManager.stop()
    val defaultExpanded = baseChapter.questions
      .firstOrNull { it.type != QuestionType.MCQ }
      ?.let { setOf(it.id) }
      ?: emptySet()
    _uiState.update {
      it.copy(
        useOriginalPreloaded = true,
        chapterContentState = ChapterContentState.Ready(
          chapter = baseChapter,
          fromCache = true,
          isAiVersion = false,
        ),
        expandedQaIds = defaultExpanded,
      )
    }
  }

  fun retryChapterLoad(forceRegenerate: Boolean = false) {
    val dest = _uiState.value.destination as? AppDestination.ChapterReader ?: return
    val (book, baseChapter) = curriculumRepository.findChapter(dest.chapterId) ?: return
    loadAiChapter(book, baseChapter, _uiState.value.preferredLanguage, forceRegenerate)
  }

  private fun loadAiChapter(
    book: Book,
    baseChapter: Chapter,
    language: ChapterLanguage,
    forceRegenerate: Boolean,
  ) {
    chapterLoadJob?.cancel()
    val cached = if (!forceRegenerate) chapterContentRepo.getCachedChapter(baseChapter, language) else null
    if (cached != null) {
      val defaultExpanded = cached.questions
        .firstOrNull { it.type != QuestionType.MCQ }
        ?.let { setOf(it.id) }
        ?: emptySet()
      _uiState.update {
        it.copy(
          chapterContentState = ChapterContentState.Ready(
            chapter = cached,
            fromCache = true,
            isAiVersion = true,
          ),
          expandedQaIds = defaultExpanded,
          cachedChapterIds = it.cachedChapterIds + baseChapter.id,
        )
      }
      return
    }

    _uiState.update {
      it.copy(
        chapterContentState = ChapterContentState.Loading(
          chapterTitle = baseChapter.title,
          language = language,
        ),
      )
    }

    chapterLoadJob = viewModelScope.launch {
      val result = chapterContentRepo.loadOrGenerateChapter(
        book = book,
        baseChapter = baseChapter,
        classLabel = curriculumRepository.classLabel(book.classId),
        subjectName = curriculumRepository.subjectName(book.subjectId),
        language = language,
        forceRegenerate = forceRegenerate,
      )
      when (result) {
        is ChapterLoadResult.Success -> {
          val defaultExpanded = result.chapter.questions
            .firstOrNull { it.type != QuestionType.MCQ }
            ?.let { setOf(it.id) }
            ?: emptySet()
          _uiState.update {
            it.copy(
              chapterContentState = ChapterContentState.Ready(
                chapter = result.chapter,
                fromCache = result.fromCache,
                isAiVersion = true,
              ),
              expandedQaIds = defaultExpanded,
              cachedChapterIds = it.cachedChapterIds + baseChapter.id,
            )
          }
        }
        is ChapterLoadResult.Error -> {
          _uiState.update {
            it.copy(
              chapterContentState = ChapterContentState.Error(
                message = result.message,
                fallbackChapter = baseChapter,
              ),
            )
          }
        }
      }
    }
  }

  fun navigateBack() {
    voiceManager.stop()
    chapterLoadJob?.cancel()
    _uiState.update { state ->
      val next = when (val dest = state.destination) {
        is AppDestination.ChapterReader -> AppDestination.BookDetail(dest.bookId)
        is AppDestination.BookDetail -> AppDestination.Home
        AppDestination.Home -> AppDestination.Home
      }
      state.copy(
        destination = next,
        chapterContentState = ChapterContentState.Idle,
        cachedChapterIds = chapterContentRepo.listCachedChapterIds(state.preferredLanguage),
      )
    }
  }

  fun updateChapterSearch(query: String) {
    _uiState.update { it.copy(chapterSearchQuery = query) }
  }

  fun selectChapterFilter(filter: ChapterFilter) {
    _uiState.update { it.copy(chapterFilter = filter) }
  }

  fun selectReaderTab(tab: ReaderTab) {
    if (_uiState.value.readerTab != tab) {
      voiceManager.stop()
      _uiState.update { it.copy(readerTab = tab) }
    }
  }

  fun selectQaFilter(filter: QaFilter) {
    _uiState.update { it.copy(qaFilter = filter) }
  }

  fun toggleBookmark(chapterId: String) {
    _uiState.update { state ->
      val updated = state.bookmarkedChapterIds.toMutableSet().apply {
        if (!add(chapterId)) remove(chapterId)
      }.toSet()
      prefs.setBookmarkedChapters(updated)
      state.copy(bookmarkedChapterIds = updated)
    }
  }

  fun toggleCompleted(chapterId: String) {
    _uiState.update { state ->
      val updated = state.completedChapterIds.toMutableSet().apply {
        if (!add(chapterId)) remove(chapterId)
      }.toSet()
      prefs.setCompletedChapters(updated)
      state.copy(completedChapterIds = updated)
    }
  }

  fun toggleQaExpanded(questionId: String) {
    _uiState.update { state ->
      val updated = state.expandedQaIds.toMutableSet().apply {
        if (!add(questionId)) remove(questionId)
      }.toSet()
      state.copy(expandedQaIds = updated)
    }
  }

  fun setAllQaExpanded(questions: List<QuestionAnswer>, expand: Boolean) {
    val nonMcqIds = questions.filter { it.type != QuestionType.MCQ }.map { it.id }.toSet()
    _uiState.update { it.copy(expandedQaIds = if (expand) nonMcqIds else emptySet()) }
  }

  fun selectMcqOption(questionId: String, optionIndex: Int) {
    _uiState.update { state ->
      val updated = state.selectedMcqAnswers.toMutableMap().apply {
        put(questionId, optionIndex)
      }
      state.copy(selectedMcqAnswers = updated)
    }
  }

  fun adjustFontScale(delta: Float) {
    _uiState.update { state ->
      val next = (state.readingFontScale + delta).coerceIn(0.85f, 1.45f)
      prefs.readingFontScale = next
      state.copy(readingFontScale = next)
    }
  }

  // ==================== VOICE ASSISTANT CONTROLS ====================

  private fun buildChapterVoiceQueue(chapter: Chapter): List<VoiceItem> {
    val items = mutableListOf<VoiceItem>()
    items.add(
      VoiceItem(
        id = "${chapter.id}_intro",
        text = "अध्याय ${chapter.number}: ${chapter.title}। ${chapter.summary}",
      ),
    )
    chapter.sections.forEachIndexed { index, section ->
      items.add(
        VoiceItem(
          id = "${chapter.id}_sec_$index",
          text = "${section.heading}। ${section.body}",
        ),
      )
    }
    if (chapter.takeaways.isNotEmpty()) {
      items.add(
        VoiceItem(
          id = "${chapter.id}_takeaways",
          text = "मुख्य बिंदु। " + chapter.takeaways.joinToString(separator = " "),
        ),
      )
    }
    return items
  }

  private fun buildQaVoiceQueue(questions: List<QuestionAnswer>): List<VoiceItem> {
    return questions.mapIndexed { idx, qa ->
      VoiceItem(
        id = qa.id,
        text = "प्रश्न ${idx + 1}: ${qa.question}। उत्तर: ${qa.answer}",
      )
    }
  }

  fun toggleVoicePlayPause(chapter: Chapter) {
    if (!chapter.isFullContentLoaded) return
    if (_uiState.value.readerTab == ReaderTab.CHAPTER) {
      voiceManager.togglePlayPause(
        fallbackItems = buildChapterVoiceQueue(chapter),
        mode = VoiceQueueMode.CHAPTER_SECTIONS,
      )
    } else {
      val filtered = filterQuestions(chapter.questions, _uiState.value.qaFilter)
      voiceManager.togglePlayPause(
        fallbackItems = buildQaVoiceQueue(filtered),
        mode = VoiceQueueMode.QA_ITEMS,
      )
    }
  }

  fun readChapterFromItem(chapter: Chapter, itemId: String) {
    if (!chapter.isFullContentLoaded) return
    val queue = buildChapterVoiceQueue(chapter)
    val startIndex = queue.indexOfFirst { it.id == itemId }.coerceAtLeast(0)
    voiceManager.startQueue(queue, VoiceQueueMode.CHAPTER_SECTIONS, startIndex)
  }

  fun readSingleQa(questions: List<QuestionAnswer>, questionId: String) {
    val queue = buildQaVoiceQueue(questions)
    val index = queue.indexOfFirst { it.id == questionId }.coerceAtLeast(0)
    _uiState.update { it.copy(expandedQaIds = it.expandedQaIds + questionId) }
    voiceManager.startQueue(queue, VoiceQueueMode.QA_ITEMS, index)
  }

  fun stopVoice() = voiceManager.stop()
  fun nextVoiceItem() = voiceManager.next()
  fun previousVoiceItem() = voiceManager.previous()

  fun cycleVoiceSpeed() {
    val next = voiceManager.cycleSpeed()
    prefs.voiceSpeed = next
  }

  fun filterQuestions(questions: List<QuestionAnswer>, filter: QaFilter): List<QuestionAnswer> {
    return when (filter) {
      QaFilter.ALL -> questions
      QaFilter.SHORT -> questions.filter { it.type == QuestionType.SHORT }
      QaFilter.LONG -> questions.filter { it.type == QuestionType.LONG }
      QaFilter.MCQ -> questions.filter { it.type == QuestionType.MCQ }
    }
  }

  override fun onCleared() {
    super.onCleared()
    chapterLoadJob?.cancel()
    voiceManager.release()
  }
}
