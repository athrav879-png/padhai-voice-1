package com.example.data

import android.content.Context
import android.content.SharedPreferences

class StudyPreferencesRepository(context: Context) {

  private val prefs: SharedPreferences =
    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

  var selectedClassId: String
    get() = prefs.getString(KEY_CLASS_ID, "class_10") ?: "class_10"
    set(value) = prefs.edit().putString(KEY_CLASS_ID, value).apply()

  var selectedSubjectId: String
    get() = prefs.getString(KEY_SUBJECT_ID, CurriculumRepository.ALL_SUBJECTS_ID)
      ?: CurriculumRepository.ALL_SUBJECTS_ID
    set(value) = prefs.edit().putString(KEY_SUBJECT_ID, value).apply()

  var lastReadChapterId: String?
    get() = prefs.getString(KEY_LAST_CHAPTER_ID, null)
    set(value) = prefs.edit().putString(KEY_LAST_CHAPTER_ID, value).apply()

  var readingFontScale: Float
    get() = prefs.getFloat(KEY_FONT_SCALE, 1.0f).coerceIn(0.85f, 1.45f)
    set(value) = prefs.edit().putFloat(KEY_FONT_SCALE, value.coerceIn(0.85f, 1.45f)).apply()

  var voiceSpeed: Float
    get() = prefs.getFloat(KEY_VOICE_SPEED, 1.0f).coerceIn(0.75f, 1.5f)
    set(value) = prefs.edit().putFloat(KEY_VOICE_SPEED, value.coerceIn(0.75f, 1.5f)).apply()

  var chapterLanguageCode: String
    get() = prefs.getString(KEY_CHAPTER_LANG, ChapterLanguage.HINDI.code)
      ?: ChapterLanguage.HINDI.code
    set(value) = prefs.edit().putString(KEY_CHAPTER_LANG, value).apply()

  fun getBookmarkedChapters(): Set<String> =
    prefs.getStringSet(KEY_BOOKMARKS, emptySet())?.toSet() ?: emptySet()

  fun setBookmarkedChapters(ids: Set<String>) {
    prefs.edit().putStringSet(KEY_BOOKMARKS, ids).apply()
  }

  fun getCompletedChapters(): Set<String> =
    prefs.getStringSet(KEY_COMPLETED, emptySet())?.toSet() ?: emptySet()

  fun setCompletedChapters(ids: Set<String>) {
    prefs.edit().putStringSet(KEY_COMPLETED, ids).apply()
  }

  companion object {
    private const val PREFS_NAME = "padhai_voice_prefs"
    private const val KEY_CLASS_ID = "selected_class_id"
    private const val KEY_SUBJECT_ID = "selected_subject_id"
    private const val KEY_LAST_CHAPTER_ID = "last_read_chapter_id"
    private const val KEY_FONT_SCALE = "reading_font_scale"
    private const val KEY_VOICE_SPEED = "voice_speed"
    private const val KEY_BOOKMARKS = "bookmarked_chapters"
    private const val KEY_COMPLETED = "completed_chapters"
    private const val KEY_CHAPTER_LANG = "chapter_language_code"
  }
}
