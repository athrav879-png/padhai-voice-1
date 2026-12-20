package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.Book
import com.example.data.Chapter
import com.example.ui.ChapterFilter
import com.example.ui.components.BookCoverArt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookDetailScreen(
  book: Book,
  classLabel: String,
  classShortLabel: String,
  subjectLabel: String,
  searchQuery: String,
  activeFilter: ChapterFilter,
  completedIds: Set<String>,
  bookmarkedIds: Set<String>,
  cachedIds: Set<String>,
  onBack: () -> Unit,
  onSearchChange: (String) -> Unit,
  onFilterChange: (ChapterFilter) -> Unit,
  onBookmarkToggle: (String) -> Unit,
  onChapterClick: (String) -> Unit,
) {
  BackHandler(onBack = onBack)

  val filteredChapters = remember(
    book.chapters,
    searchQuery,
    activeFilter,
    completedIds,
    bookmarkedIds,
    cachedIds,
  ) {
    book.chapters.filter { ch ->
      val isOfflineAvailable = ch.isFullContentLoaded || ch.id in cachedIds
      val matchesQuery = searchQuery.isBlank() ||
        ch.title.contains(searchQuery, ignoreCase = true) ||
        ch.summary.contains(searchQuery, ignoreCase = true)
      val matchesFilter = when (activeFilter) {
        ChapterFilter.ALL -> true
        ChapterFilter.UNREAD -> ch.id !in completedIds
        ChapterFilter.OFFLINE -> isOfflineAvailable
        ChapterFilter.COMPLETED -> ch.id in completedIds
        ChapterFilter.BOOKMARKED -> ch.id in bookmarkedIds
      }
      matchesQuery && matchesFilter
    }
  }

  val completedCount = book.chapters.count { it.id in completedIds }
  val offlineReadyCount = book.chapters.count { it.isFullContentLoaded || it.id in cachedIds }
  val progress = completedCount.toFloat() / book.chapters.size.coerceAtLeast(1).toFloat()

  Scaffold(
    containerColor = MaterialTheme.colorScheme.background,
    topBar = {
      TopAppBar(
        title = {
          Text(
            text = "$classLabel · $subjectLabel",
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        },
        navigationIcon = {
          IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("book_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
              contentDescription = stringResource(R.string.back_cd),
            )
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = MaterialTheme.colorScheme.background,
          titleContentColor = MaterialTheme.colorScheme.onBackground,
        ),
      )
    },
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      LazyColumn(
        modifier = Modifier
          .fillMaxSize()
          .widthIn(max = 720.dp),
        contentPadding = PaddingValues(bottom = 28.dp),
      ) {
        // Book Hero Summary Card
        item {
          Card(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 20.dp, vertical = 8.dp),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              BookCoverArt(
                book = book,
                classShortLabel = classShortLabel,
                modifier = Modifier
                  .width(92.dp)
                  .height(124.dp),
              )
              Spacer(modifier = Modifier.width(16.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = book.boardLabel,
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.secondary,
                  fontWeight = FontWeight.Bold,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = book.title,
                  style = MaterialTheme.typography.headlineSmall,
                  color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = book.subtitle,
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(12.dp))
                LinearProgressIndicator(
                  progress = { progress },
                  modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(4.dp)),
                  color = MaterialTheme.colorScheme.tertiary,
                  trackColor = MaterialTheme.colorScheme.surfaceVariant,
                  strokeCap = StrokeCap.Round,
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                  text = stringResource(
                    R.string.book_progress_format,
                    completedCount,
                    book.chapters.size,
                    offlineReadyCount,
                  ),
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }

        // Complete Syllabus Banner
        item {
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 20.dp, vertical = 4.dp),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = Icons.Rounded.OfflinePin,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = stringResource(R.string.book_full_syllabus_note, book.chapters.size),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
              )
            }
          }
        }

        // Search Chapters Input
        item {
          Spacer(modifier = Modifier.height(8.dp))
          OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            singleLine = true,
            placeholder = { Text(stringResource(R.string.search_chapters_hint)) },
            leadingIcon = {
              Icon(
                imageVector = Icons.Rounded.Search,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            },
            trailingIcon = {
              if (searchQuery.isNotEmpty()) {
                IconButton(onClick = { onSearchChange("") }) {
                  Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = "Clear search",
                  )
                }
              }
            },
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
              focusedContainerColor = MaterialTheme.colorScheme.surface,
              unfocusedContainerColor = MaterialTheme.colorScheme.surface,
              focusedBorderColor = MaterialTheme.colorScheme.primary,
              unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
            ),
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 20.dp)
              .testTag("chapter_search_input"),
          )
        }

        // Filter Chips
        item {
          Spacer(modifier = Modifier.height(10.dp))
          LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            val chips = listOf(
              ChapterFilter.ALL to R.string.filter_all,
              ChapterFilter.OFFLINE to R.string.filter_offline,
              ChapterFilter.UNREAD to R.string.filter_unread,
              ChapterFilter.COMPLETED to R.string.filter_completed,
              ChapterFilter.BOOKMARKED to R.string.filter_bookmarked,
            )
            items(chips) { (filter, labelRes) ->
              FilterChip(
                selected = activeFilter == filter,
                onClick = { onFilterChange(filter) },
                label = { Text(stringResource(labelRes)) },
                colors = FilterChipDefaults.filterChipColors(
                  selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                  selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
                modifier = Modifier.testTag("chapter_filter_${filter.name.lowercase()}"),
              )
            }
          }
          Spacer(modifier = Modifier.height(10.dp))
        }

        // Chapters Heading
        item {
          Text(
            text = "All Chapters (${filteredChapters.size})",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp),
          )
        }

        // Chapter Cards
        if (filteredChapters.isEmpty()) {
          item {
            Box(
              modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = "No chapters match your current filter.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        } else {
          items(filteredChapters, key = { it.id }) { chapter ->
            ChapterListCard(
              chapter = chapter,
              isCompleted = chapter.id in completedIds,
              isBookmarked = chapter.id in bookmarkedIds,
              isCachedOffline = chapter.id in cachedIds,
              onBookmarkToggle = { onBookmarkToggle(chapter.id) },
              onClick = { onChapterClick(chapter.id) },
              modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp),
            )
          }
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChapterListCard(
  chapter: Chapter,
  isCompleted: Boolean,
  isBookmarked: Boolean,
  isCachedOffline: Boolean,
  onBookmarkToggle: () -> Unit,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val isPreloaded = chapter.isFullContentLoaded
  val isReadyOffline = isPreloaded || isCachedOffline

  Card(
    onClick = onClick,
    modifier = modifier
      .fillMaxWidth()
      .testTag("chapter_item_${chapter.id}"),
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(
      width = 1.dp,
      color = if (isCompleted) {
        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)
      } else {
        MaterialTheme.colorScheme.outlineVariant
      },
    ),
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(start = 16.dp, top = 14.dp, bottom = 14.dp, end = 6.dp),
      verticalAlignment = Alignment.Top,
    ) {
      Surface(
        shape = CircleShape,
        color = if (isCompleted) {
          MaterialTheme.colorScheme.tertiaryContainer
        } else if (isReadyOffline) {
          MaterialTheme.colorScheme.primaryContainer
        } else {
          MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
        },
        modifier = Modifier.size(40.dp),
      ) {
        Box(contentAlignment = Alignment.Center) {
          if (isCompleted) {
            Icon(
              imageVector = Icons.Rounded.CheckCircle,
              contentDescription = stringResource(R.string.chapter_completed),
              tint = MaterialTheme.colorScheme.tertiary,
              modifier = Modifier.size(22.dp),
            )
          } else {
            Text(
              text = chapter.number.toString().padStart(2, '0'),
              style = MaterialTheme.typography.titleSmall,
              color = if (isReadyOffline) {
                MaterialTheme.colorScheme.onPrimaryContainer
              } else {
                MaterialTheme.colorScheme.onSecondaryContainer
              },
              fontWeight = FontWeight.Bold,
            )
          }
        }
      }
      Spacer(modifier = Modifier.width(14.dp))
      Column(modifier = Modifier.weight(1f)) {
        Text(
          text = chapter.title,
          style = MaterialTheme.typography.titleMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
          text = chapter.summary,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(10.dp))
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          MetaPill(
            icon = Icons.Rounded.Schedule,
            text = "${chapter.readMinutes} min",
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          MetaPill(
            icon = Icons.Rounded.Quiz,
            text = if (isPreloaded) "${chapter.questions.size} Q&A" else "7 Q&A",
            tint = MaterialTheme.colorScheme.tertiary,
          )
          MetaPill(
            icon = Icons.Rounded.GraphicEq,
            text = "हिंदी",
            tint = MaterialTheme.colorScheme.secondary,
          )
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = if (isReadyOffline) {
              MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)
            } else {
              MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
            },
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Icon(
                imageVector = if (isReadyOffline) Icons.Rounded.OfflinePin else Icons.Rounded.CloudDownload,
                contentDescription = null,
                tint = if (isReadyOffline) {
                  MaterialTheme.colorScheme.onTertiaryContainer
                } else {
                  MaterialTheme.colorScheme.onSecondaryContainer
                },
                modifier = Modifier.size(12.dp),
              )
              Spacer(modifier = Modifier.width(3.dp))
              Text(
                text = stringResource(
                  when {
                    isCachedOffline -> R.string.chapter_badge_saved
                    isPreloaded -> R.string.chapter_badge_offline
                    else -> R.string.chapter_badge_load
                  },
                ),
                style = MaterialTheme.typography.labelSmall,
                color = if (isReadyOffline) {
                  MaterialTheme.colorScheme.onTertiaryContainer
                } else {
                  MaterialTheme.colorScheme.onSecondaryContainer
                },
              )
            }
          }
        }
      }
      IconButton(
        onClick = onBookmarkToggle,
        modifier = Modifier.testTag("bookmark_chapter_${chapter.id}"),
      ) {
        Icon(
          imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
          contentDescription = stringResource(R.string.bookmark_cd),
          tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    }
  }
}

@Composable
private fun MetaPill(
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  text: String,
  tint: androidx.compose.ui.graphics.Color,
) {
  Row(verticalAlignment = Alignment.CenterVertically) {
    Icon(
      imageVector = icon,
      contentDescription = null,
      tint = tint,
      modifier = Modifier.size(14.dp),
    )
    Spacer(modifier = Modifier.width(3.dp))
    Text(
      text = text,
      style = MaterialTheme.typography.labelSmall,
      color = tint,
    )
  }
}
