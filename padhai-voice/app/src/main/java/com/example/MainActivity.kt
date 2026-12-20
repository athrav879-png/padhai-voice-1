package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AppDestination
import com.example.ui.MainViewModel
import com.example.ui.screens.BookDetailScreen
import com.example.ui.screens.ChapterReaderScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.PadhaiVoiceTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    // Configure Firebase App Check with launch intent before any UI or Firebase calls.
    configureAppCheck(this, intent)

    enableEdgeToEdge()
    setContent {
      PadhaiVoiceTheme {
        PadhaiVoiceApp()
      }
    }
  }
}

@Composable
fun PadhaiVoiceApp(
  viewModel: MainViewModel = viewModel(),
) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()
  val voiceState by viewModel.voiceState.collectAsStateWithLifecycle()
  val repository = viewModel.curriculumRepository

  AnimatedContent(
    targetState = state.destination,
    transitionSpec = {
      val goingForward = when {
        initialState is AppDestination.Home && targetState !is AppDestination.Home -> true
        initialState is AppDestination.BookDetail && targetState is AppDestination.ChapterReader -> true
        else -> false
      }
      if (goingForward) {
        (slideInHorizontally { it / 4 } + fadeIn()) togetherWith
          (slideOutHorizontally { -it / 4 } + fadeOut())
      } else {
        (slideInHorizontally { -it / 4 } + fadeIn()) togetherWith
          (slideOutHorizontally { it / 4 } + fadeOut())
      }
    },
    label = "screen_navigation",
  ) { destination ->
    when (destination) {
      AppDestination.Home -> {
        HomeScreen(
          state = state,
          repository = repository,
          onClassSelected = viewModel::selectClass,
          onSubjectSelected = viewModel::selectSubject,
          onBookClicked = viewModel::openBook,
          onChapterClicked = { bookId, chapterId ->
            viewModel.openChapter(bookId, chapterId)
          },
        )
      }

      is AppDestination.BookDetail -> {
        val book = repository.findBook(destination.bookId)
        if (book != null) {
          BookDetailScreen(
            book = book,
            classLabel = repository.classLabel(book.classId),
            classShortLabel = repository.classes.firstOrNull { it.id == book.classId }?.shortTag ?: "",
            subjectLabel = repository.subjectName(book.subjectId),
            searchQuery = state.chapterSearchQuery,
            activeFilter = state.chapterFilter,
            completedIds = state.completedChapterIds,
            bookmarkedIds = state.bookmarkedChapterIds,
            cachedIds = state.cachedChapterIds,
            onBack = viewModel::navigateBack,
            onSearchChange = viewModel::updateChapterSearch,
            onFilterChange = viewModel::selectChapterFilter,
            onBookmarkToggle = viewModel::toggleBookmark,
            onChapterClick = { chapterId -> viewModel.openChapter(book.id, chapterId) },
          )
        } else {
          HomeScreen(
            state = state,
            repository = repository,
            onClassSelected = viewModel::selectClass,
            onSubjectSelected = viewModel::selectSubject,
            onBookClicked = viewModel::openBook,
            onChapterClicked = { bookId, chapterId ->
              viewModel.openChapter(bookId, chapterId)
            },
          )
        }
      }

      is AppDestination.ChapterReader -> {
        val found = repository.findChapter(destination.chapterId)
        if (found != null) {
          val (book, baseChapter) = found
          val contentState = state.chapterContentState
          val activeChapter = when (contentState) {
            is com.example.ui.ChapterContentState.Ready -> contentState.chapter
            else -> baseChapter
          }
          val filteredQuestions = viewModel.filterQuestions(activeChapter.questions, state.qaFilter)
          ChapterReaderScreen(
            book = book,
            baseChapter = baseChapter,
            chapter = activeChapter,
            contentState = contentState,
            preferredLanguage = state.preferredLanguage,
            useOriginalPreloaded = state.useOriginalPreloaded,
            activeTab = state.readerTab,
            qaFilter = state.qaFilter,
            filteredQuestions = filteredQuestions,
            expandedQaIds = state.expandedQaIds,
            selectedMcqAnswers = state.selectedMcqAnswers,
            isBookmarked = baseChapter.id in state.bookmarkedChapterIds,
            isCompleted = baseChapter.id in state.completedChapterIds,
            fontScale = state.readingFontScale,
            voiceState = voiceState,
            onBack = viewModel::navigateBack,
            onTabChange = viewModel::selectReaderTab,
            onLanguageSelected = viewModel::switchChapterLanguage,
            onUseOriginal = viewModel::showOriginalPreloadedChapter,
            onRetryLoad = { viewModel.retryChapterLoad(forceRegenerate = false) },
            onBookmarkToggle = { viewModel.toggleBookmark(baseChapter.id) },
            onCompletedToggle = { viewModel.toggleCompleted(baseChapter.id) },
            onFontScaleChange = viewModel::adjustFontScale,
            onReadFromItem = { itemId -> viewModel.readChapterFromItem(activeChapter, itemId) },
            onPlayPauseVoice = { viewModel.toggleVoicePlayPause(activeChapter) },
            onPrevVoice = viewModel::previousVoiceItem,
            onNextVoice = viewModel::nextVoiceItem,
            onStopVoice = viewModel::stopVoice,
            onCycleVoiceSpeed = viewModel::cycleVoiceSpeed,
            onQaFilterChange = viewModel::selectQaFilter,
            onToggleQaExpanded = viewModel::toggleQaExpanded,
            onSetAllQaExpanded = { expand -> viewModel.setAllQaExpanded(filteredQuestions, expand) },
            onSelectMcqOption = viewModel::selectMcqOption,
            onListenQa = { qaId -> viewModel.readSingleQa(filteredQuestions, qaId) },
          )
        }
      }
    }
  }
}
