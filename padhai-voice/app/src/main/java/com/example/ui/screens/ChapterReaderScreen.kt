package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CheckCircleOutline
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.TextDecrease
import androidx.compose.material.icons.rounded.TextIncrease
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.Book
import com.example.data.Chapter
import com.example.data.ChapterLanguage
import com.example.data.QuestionAnswer
import com.example.ui.ChapterContentState
import com.example.ui.QaFilter
import com.example.ui.ReaderTab
import com.example.ui.components.VoiceAssistantDock
import com.example.ui.theme.ReadingFontFamily
import com.example.voice.VoiceQueueMode
import com.example.voice.VoiceUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChapterReaderScreen(
  book: Book,
  baseChapter: Chapter,
  chapter: Chapter,
  contentState: ChapterContentState,
  preferredLanguage: ChapterLanguage,
  useOriginalPreloaded: Boolean,
  activeTab: ReaderTab,
  qaFilter: QaFilter,
  filteredQuestions: List<QuestionAnswer>,
  expandedQaIds: Set<String>,
  selectedMcqAnswers: Map<String, Int>,
  isBookmarked: Boolean,
  isCompleted: Boolean,
  fontScale: Float,
  voiceState: VoiceUiState,
  onBack: () -> Unit,
  onTabChange: (ReaderTab) -> Unit,
  onLanguageSelected: (ChapterLanguage) -> Unit,
  onUseOriginal: () -> Unit,
  onRetryLoad: () -> Unit,
  onBookmarkToggle: () -> Unit,
  onCompletedToggle: () -> Unit,
  onFontScaleChange: (Float) -> Unit,
  onReadFromItem: (String) -> Unit,
  onPlayPauseVoice: () -> Unit,
  onPrevVoice: () -> Unit,
  onNextVoice: () -> Unit,
  onStopVoice: () -> Unit,
  onCycleVoiceSpeed: () -> Unit,
  onQaFilterChange: (QaFilter) -> Unit,
  onToggleQaExpanded: (String) -> Unit,
  onSetAllQaExpanded: (Boolean) -> Unit,
  onSelectMcqOption: (String, Int) -> Unit,
  onListenQa: (String) -> Unit,
) {
  BackHandler(onBack = onBack)

  val isContentReady = contentState is ChapterContentState.Ready

  Scaffold(
    containerColor = MaterialTheme.colorScheme.background,
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text(
              text = "Chapter ${baseChapter.number}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.secondary,
              fontWeight = FontWeight.Bold,
            )
            Text(
              text = chapter.title,
              style = MaterialTheme.typography.titleMedium,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
          }
        },
        navigationIcon = {
          IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("reader_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
              contentDescription = stringResource(R.string.back_cd),
            )
          }
        },
        actions = {
          IconButton(
            onClick = { onFontScaleChange(-0.1f) },
            enabled = fontScale > 0.86f,
            modifier = Modifier.testTag("font_decrease_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.TextDecrease,
              contentDescription = stringResource(R.string.font_smaller_cd),
              modifier = Modifier.size(21.dp),
            )
          }
          IconButton(
            onClick = { onFontScaleChange(0.1f) },
            enabled = fontScale < 1.44f,
            modifier = Modifier.testTag("font_increase_button"),
          ) {
            Icon(
              imageVector = Icons.Rounded.TextIncrease,
              contentDescription = stringResource(R.string.font_larger_cd),
              modifier = Modifier.size(21.dp),
            )
          }
          IconButton(
            onClick = onBookmarkToggle,
            modifier = Modifier.testTag("reader_bookmark_button"),
          ) {
            Icon(
              imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
              contentDescription = stringResource(R.string.bookmark_cd),
              tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface,
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = MaterialTheme.colorScheme.background,
          titleContentColor = MaterialTheme.colorScheme.onBackground,
        ),
      )
    },
    bottomBar = {
      if (isContentReady) {
        Box(
          modifier = Modifier.fillMaxWidth(),
          contentAlignment = Alignment.Center,
        ) {
          VoiceAssistantDock(
            voiceState = voiceState,
            onPlayPause = onPlayPauseVoice,
            onPrevious = onPrevVoice,
            onNext = onNextVoice,
            onStop = onStopVoice,
            onCycleSpeed = onCycleVoiceSpeed,
            modifier = Modifier.widthIn(max = 680.dp),
          )
        }
      }
    },
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
      horizontalAlignment = Alignment.CenterHorizontally,
    ) {
      // Language Toggle Row
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .widthIn(max = 680.dp)
          .padding(horizontal = 20.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          imageVector = Icons.Rounded.Translate,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
          modifier = Modifier.size(16.dp),
        )
        if (baseChapter.isFullContentLoaded) {
          FilterChip(
            selected = useOriginalPreloaded,
            onClick = onUseOriginal,
            label = { Text(stringResource(R.string.chapter_lang_read_original)) },
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
              selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
            modifier = Modifier.testTag("lang_chip_original"),
          )
          FilterChip(
            selected = !useOriginalPreloaded && preferredLanguage == ChapterLanguage.HINDI,
            onClick = { onLanguageSelected(ChapterLanguage.HINDI) },
            label = { Text(stringResource(R.string.chapter_lang_read_hindi)) },
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
              selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
            ),
            modifier = Modifier.testTag("lang_chip_hindi"),
          )
        } else {
          FilterChip(
            selected = preferredLanguage == ChapterLanguage.HINDI,
            onClick = { onLanguageSelected(ChapterLanguage.HINDI) },
            label = { Text(stringResource(R.string.chapter_lang_hindi)) },
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
              selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
            ),
            modifier = Modifier.testTag("lang_chip_hindi"),
          )
          FilterChip(
            selected = preferredLanguage == ChapterLanguage.ENGLISH,
            onClick = { onLanguageSelected(ChapterLanguage.ENGLISH) },
            label = { Text(stringResource(R.string.chapter_lang_english)) },
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
              selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
            modifier = Modifier.testTag("lang_chip_english"),
          )
        }
      }

      when (contentState) {
        is ChapterContentState.Loading -> {
          ChapterLoadingView(
            title = contentState.chapterTitle,
            summary = baseChapter.summary,
          )
        }

        is ChapterContentState.Error -> {
          ChapterErrorView(
            title = baseChapter.title,
            errorMessage = contentState.message,
            onRetry = onRetryLoad,
          )
        }

        ChapterContentState.Idle -> {
          ChapterLoadingView(
            title = baseChapter.title,
            summary = baseChapter.summary,
          )
        }

        is ChapterContentState.Ready -> {
          // Segmented Pill Switch: Chapter | Q & A
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
              .fillMaxWidth()
              .widthIn(max = 680.dp)
              .padding(horizontal = 20.dp, vertical = 6.dp),
          ) {
            Row(
              modifier = Modifier.padding(4.dp),
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              ReaderTabPill(
                selected = activeTab == ReaderTab.CHAPTER,
                label = stringResource(R.string.tab_chapter),
                icon = Icons.AutoMirrored.Rounded.MenuBook,
                onClick = { onTabChange(ReaderTab.CHAPTER) },
                modifier = Modifier
                  .weight(1f)
                  .testTag("tab_chapter"),
              )
              ReaderTabPill(
                selected = activeTab == ReaderTab.QA,
                label = "${stringResource(R.string.tab_qa)} (${chapter.questions.size})",
                icon = Icons.Rounded.Quiz,
                onClick = { onTabChange(ReaderTab.QA) },
                modifier = Modifier
                  .weight(1f)
                  .testTag("tab_qa"),
              )
            }
          }

          if (activeTab == ReaderTab.CHAPTER) {
            ChapterTextBody(
              book = book,
              chapter = chapter,
              isCompleted = isCompleted,
              fontScale = fontScale,
              voiceState = voiceState,
              onReadFromItem = onReadFromItem,
              onCompletedToggle = onCompletedToggle,
              onOpenQaTab = { onTabChange(ReaderTab.QA) },
            )
          } else {
            ChapterQaTab(
              allQuestions = chapter.questions,
              filteredQuestions = filteredQuestions,
              activeFilter = qaFilter,
              expandedQaIds = expandedQaIds,
              selectedMcqAnswers = selectedMcqAnswers,
              activeVoiceItemId = if (voiceState.mode == VoiceQueueMode.QA_ITEMS) voiceState.activeItemId else null,
              isSpeaking = voiceState.isSpeaking,
              fontScale = fontScale,
              onFilterChange = onQaFilterChange,
              onToggleExpanded = onToggleQaExpanded,
              onSetAllExpanded = onSetAllQaExpanded,
              onSelectMcqOption = onSelectMcqOption,
              onListenQa = onListenQa,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun ChapterLoadingView(
  title: String,
  summary: String,
) {
  Box(
    modifier = Modifier
      .fillMaxSize()
      .padding(28.dp),
    contentAlignment = Alignment.Center,
  ) {
    Card(
      shape = RoundedCornerShape(24.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 460.dp)
        .testTag("chapter_loading_card"),
    ) {
      Column(
        modifier = Modifier.padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        CircularProgressIndicator(
          color = MaterialTheme.colorScheme.secondary,
          strokeWidth = 4.dp,
          modifier = Modifier.size(48.dp),
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(
          text = stringResource(R.string.chapter_generating_title),
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onSurface,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = title,
          style = MaterialTheme.typography.titleSmall,
          color = MaterialTheme.colorScheme.secondary,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text = stringResource(R.string.chapter_generating_subtitle),
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text = summary,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
      }
    }
  }
}

@Composable
private fun ChapterErrorView(
  title: String,
  errorMessage: String,
  onRetry: () -> Unit,
) {
  Box(
    modifier = Modifier
      .fillMaxSize()
      .padding(28.dp),
    contentAlignment = Alignment.Center,
  ) {
    Card(
      shape = RoundedCornerShape(24.dp),
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.4f)),
      modifier = Modifier
        .fillMaxWidth()
        .widthIn(max = 460.dp)
        .testTag("chapter_error_card"),
    ) {
      Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
      ) {
        Icon(
          imageVector = Icons.Rounded.CloudOff,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.error,
          modifier = Modifier.size(44.dp),
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
          text = stringResource(R.string.chapter_load_error_title),
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onSurface,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = title,
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
          text = errorMessage,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(
          onClick = onRetry,
          shape = RoundedCornerShape(14.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
          ),
          modifier = Modifier
            .height(48.dp)
            .testTag("retry_chapter_load_button"),
        ) {
          Icon(imageVector = Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text(text = stringResource(R.string.retry_label))
        }
      }
    }
  }
}

@Composable
private fun ReaderTabPill(
  selected: Boolean,
  label: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(12.dp),
    color = if (selected) MaterialTheme.colorScheme.surface else Color.Transparent,
    shadowElevation = if (selected) 2.dp else 0.dp,
    modifier = modifier.height(48.dp),
  ) {
    Row(
      horizontalArrangement = Arrangement.Center,
      verticalAlignment = Alignment.CenterVertically,
      modifier = Modifier.padding(horizontal = 12.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.size(18.dp),
      )
      Spacer(modifier = Modifier.width(6.dp))
      Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
      )
    }
  }
}

@Composable
private fun ChapterTextBody(
  book: Book,
  chapter: Chapter,
  isCompleted: Boolean,
  fontScale: Float,
  voiceState: VoiceUiState,
  onReadFromItem: (String) -> Unit,
  onCompletedToggle: () -> Unit,
  onOpenQaTab: () -> Unit,
) {
  val listState = rememberLazyListState()
  val activeId = if (voiceState.mode == VoiceQueueMode.CHAPTER_SECTIONS) voiceState.activeItemId else null

  LaunchedEffect(activeId) {
    if (activeId == null) return@LaunchedEffect
    val targetIndex = when {
      activeId == "${chapter.id}_intro" -> 0
      activeId == "${chapter.id}_takeaways" -> chapter.sections.size + 2
      activeId.startsWith("${chapter.id}_sec_") -> {
        val secIdx = activeId.substringAfterLast("_").toIntOrNull() ?: return@LaunchedEffect
        secIdx + 2
      }
      else -> return@LaunchedEffect
    }
    listState.animateScrollToItem(targetIndex)
  }

  val introId = "${chapter.id}_intro"
  val isIntroActive = activeId == introId
  val takeawaysId = "${chapter.id}_takeaways"
  val isTakeawaysActive = activeId == takeawaysId

  LazyColumn(
    state = listState,
    modifier = Modifier
      .fillMaxSize()
      .widthIn(max = 680.dp),
    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    // Chapter Title & Intro Card (tappable to listen from start)
    item(key = introId) {
      val bgColor by animateColorAsState(
        targetValue = if (isIntroActive) {
          MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
        } else {
          MaterialTheme.colorScheme.surface
        },
        label = "intro_bg",
      )
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .clickable { onReadFromItem(introId) }
          .testTag("chapter_intro_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        border = BorderStroke(
          width = if (isIntroActive) 2.dp else 1.dp,
          color = if (isIntroActive) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant,
        ),
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "${book.title} · Ch ${chapter.number}",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.secondary,
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Rounded.Schedule,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(14.dp),
              )
              Spacer(modifier = Modifier.width(4.dp))
              Text(
                text = "${chapter.readMinutes} min",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = chapter.title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Spacer(modifier = Modifier.height(8.dp))
          Text(
            text = chapter.summary,
            fontFamily = ReadingFontFamily,
            fontSize = (15.5f * fontScale).sp,
            lineHeight = (24f * fontScale).sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Spacer(modifier = Modifier.height(10.dp))
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Rounded.VolumeUp,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.secondary,
              modifier = Modifier.size(16.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = stringResource(R.string.tap_to_read_hint),
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.secondary,
            )
          }
        }
      }
    }

    // Learning Objectives Box
    item(key = "objectives") {
      Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(modifier = Modifier.padding(16.dp)) {
          Text(
            text = stringResource(R.string.learning_objectives),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onTertiaryContainer,
          )
          Spacer(modifier = Modifier.height(8.dp))
          chapter.objectives.forEach { goal ->
            Row(
              modifier = Modifier.padding(vertical = 3.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Box(
                modifier = Modifier
                  .padding(top = 7.dp)
                  .size(6.dp)
                  .clip(CircleShape)
                  .background(MaterialTheme.colorScheme.tertiary),
              )
              Spacer(modifier = Modifier.width(10.dp))
              Text(
                text = goal,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onTertiaryContainer,
              )
            }
          }
        }
      }
    }

    // Full Chapter Sections
    itemsIndexed(
      items = chapter.sections,
      key = { idx, _ -> "${chapter.id}_sec_$idx" },
    ) { index, section ->
      val itemId = "${chapter.id}_sec_$index"
      val isActive = activeId == itemId
      val cardColor by animateColorAsState(
        targetValue = if (isActive) {
          MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
        } else {
          MaterialTheme.colorScheme.surface
        },
        label = "section_bg",
      )

      Surface(
        modifier = Modifier
          .fillMaxWidth()
          .clickable { onReadFromItem(itemId) }
          .testTag("chapter_section_$index"),
        shape = RoundedCornerShape(18.dp),
        color = cardColor,
        border = BorderStroke(
          width = if (isActive) 2.dp else 1.dp,
          color = if (isActive) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant,
        ),
      ) {
        Row(modifier = Modifier.fillMaxWidth()) {
          if (isActive) {
            Box(
              modifier = Modifier
                .width(5.dp)
                .height(48.dp)
                .padding(top = 14.dp)
                .clip(RoundedCornerShape(topEnd = 4.dp, bottomEnd = 4.dp))
                .background(MaterialTheme.colorScheme.secondary),
            )
          }
          Column(
            modifier = Modifier
              .weight(1f)
              .padding(horizontal = 18.dp, vertical = 16.dp),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Text(
                text = section.heading,
                style = MaterialTheme.typography.titleMedium,
                color = if (isActive) {
                  MaterialTheme.colorScheme.onSecondaryContainer
                } else {
                  MaterialTheme.colorScheme.primary
                },
                modifier = Modifier.weight(1f),
              )
              Icon(
                imageVector = Icons.Rounded.VolumeUp,
                contentDescription = "Listen to section ${index + 1}",
                tint = if (isActive) {
                  MaterialTheme.colorScheme.secondary
                } else {
                  MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)
                },
                modifier = Modifier.size(18.dp),
              )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
              text = section.body,
              fontFamily = ReadingFontFamily,
              fontSize = (16.5f * fontScale).sp,
              lineHeight = (27f * fontScale).sp,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }
    }

    // Key Takeaways Card
    item(key = takeawaysId) {
      val bg by animateColorAsState(
        targetValue = if (isTakeawaysActive) {
          MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
        } else {
          MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
        },
        label = "takeaways_bg",
      )
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .clickable { onReadFromItem(takeawaysId) },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = bg),
        border = BorderStroke(
          width = if (isTakeawaysActive) 2.dp else 1.dp,
          color = if (isTakeawaysActive) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary.copy(alpha = 0.25f),
        ),
      ) {
        Column(modifier = Modifier.padding(18.dp)) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Rounded.Lightbulb,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.secondary,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = stringResource(R.string.key_takeaways),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
          Spacer(modifier = Modifier.height(10.dp))
          chapter.takeaways.forEach { point ->
            Row(
              modifier = Modifier.padding(vertical = 4.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Text(
                text = "✓",
                color = MaterialTheme.colorScheme.tertiary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(end = 8.dp),
              )
              Text(
                text = point,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }
        }
      }
    }

    // Complete & Practice Q&A Footer Actions
    item(key = "footer_actions") {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 4.dp, bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Button(
          onClick = onOpenQaTab,
          shape = RoundedCornerShape(16.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = Color.White,
          ),
          modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .testTag("practice_qa_button"),
        ) {
          Icon(imageVector = Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(20.dp))
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "${stringResource(R.string.practice_qa_cta)} (${chapter.questions.size})",
            style = MaterialTheme.typography.labelLarge,
          )
          Spacer(modifier = Modifier.width(6.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
        }

        Surface(
          onClick = onCompletedToggle,
          shape = RoundedCornerShape(16.dp),
          color = if (isCompleted) {
            MaterialTheme.colorScheme.tertiaryContainer
          } else {
            MaterialTheme.colorScheme.surface
          },
          border = BorderStroke(
            1.dp,
            if (isCompleted) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outlineVariant,
          ),
          modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .testTag("mark_complete_button"),
        ) {
          Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = if (isCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.CheckCircleOutline,
              contentDescription = null,
              tint = if (isCompleted) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
              text = stringResource(
                if (isCompleted) R.string.chapter_completed else R.string.mark_complete,
              ),
              style = MaterialTheme.typography.labelLarge,
              color = if (isCompleted) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }
    }
  }
}
