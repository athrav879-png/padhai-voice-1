package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.Book
import com.example.data.CurriculumRepository
import com.example.ui.AppUiState
import com.example.ui.components.BookCoverArt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
  state: AppUiState,
  repository: CurriculumRepository,
  onClassSelected: (String) -> Unit,
  onSubjectSelected: (String) -> Unit,
  onBookClicked: (String) -> Unit,
  onChapterClicked: (bookId: String, chapterId: String) -> Unit,
) {
  val selectedClass = state.classes.firstOrNull { it.id == state.selectedClassId }
  val selectedSubjectLabel = if (state.selectedSubjectId == CurriculumRepository.ALL_SUBJECTS_ID) {
    stringResource(R.string.all_subjects)
  } else {
    state.availableSubjects.firstOrNull { it.id == state.selectedSubjectId }?.let {
      "${it.name} (${it.hindiHint})"
    } ?: stringResource(R.string.all_subjects)
  }

  val lastReadEntry = state.lastReadChapterId?.let { repository.findChapter(it) }
  val bookmarkedEntries = state.bookmarkedChapterIds.mapNotNull { repository.findChapter(it) }

  Box(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .windowInsetsPadding(WindowInsets.safeDrawing),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .widthIn(max = 720.dp),
      contentPadding = PaddingValues(bottom = 28.dp),
    ) {
      // Top Brand Header
      item {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(46.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                contentDescription = stringResource(R.string.app_name),
                tint = Color.White,
                modifier = Modifier.size(24.dp),
              )
            }
          }
          Spacer(modifier = Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = stringResource(R.string.app_name),
              style = MaterialTheme.typography.headlineMedium,
              color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
              text = stringResource(R.string.tagline),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier.size(42.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Rounded.GraphicEq,
                contentDescription = stringResource(R.string.voice_assistant_title),
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(20.dp),
              )
            }
          }
        }
      }

      // Hero Banner Card
      item {
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(168.dp),
          shape = RoundedCornerShape(24.dp),
          elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        ) {
          Box(modifier = Modifier.fillMaxSize()) {
            Image(
              painter = painterResource(id = R.drawable.img_study_hero_1797675292195),
              contentDescription = stringResource(R.string.hero_title),
              contentScale = ContentScale.Crop,
              modifier = Modifier.fillMaxSize(),
            )
            Box(
              modifier = Modifier
                .fillMaxSize()
                .background(
                  Brush.horizontalGradient(
                    colors = listOf(
                      Color(0xFFFAF6F0).copy(alpha = 0.96f),
                      Color(0xFFFAF6F0).copy(alpha = 0.80f),
                      Color.Transparent,
                    ),
                  ),
                ),
            )
            Column(
              modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .fillMaxWidth(0.68f),
              verticalArrangement = Arrangement.Center,
            ) {
              Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(8.dp),
              ) {
                Text(
                  text = "AUDIO TEXTBOOKS",
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onSecondaryContainer,
                  fontWeight = FontWeight.Bold,
                  modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                )
              }
              Spacer(modifier = Modifier.height(8.dp))
              Text(
                text = stringResource(R.string.hero_title),
                style = MaterialTheme.typography.titleLarge,
                color = Color(0xFF1E1A16),
                maxLines = 2,
              )
              Spacer(modifier = Modifier.height(4.dp))
              Text(
                text = stringResource(R.string.hero_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF5C5349),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
              )
            }
          }
        }
      }

      // Class & Subject Dropdown Card
      item {
        Spacer(modifier = Modifier.height(20.dp))
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
          shape = RoundedCornerShape(22.dp),
          colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        ) {
          Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Icon(
                imageVector = Icons.Rounded.AutoStories,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
              )
              Spacer(modifier = Modifier.width(8.dp))
              Text(
                text = stringResource(R.string.select_your_course),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Class Dropdown
            var classMenuExpanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
              expanded = classMenuExpanded,
              onExpandedChange = { classMenuExpanded = !classMenuExpanded },
              modifier = Modifier.fillMaxWidth(),
            ) {
              OutlinedTextField(
                value = selectedClass?.label ?: "",
                onValueChange = {},
                readOnly = true,
                singleLine = true,
                label = { Text(stringResource(R.string.label_class)) },
                leadingIcon = {
                  Icon(
                    imageVector = Icons.Rounded.School,
                    contentDescription = stringResource(R.string.label_class),
                    tint = MaterialTheme.colorScheme.primary,
                  )
                },
                trailingIcon = {
                  ExposedDropdownMenuDefaults.TrailingIcon(expanded = classMenuExpanded)
                },
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                  focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                  unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                  focusedBorderColor = MaterialTheme.colorScheme.primary,
                  unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                ),
                modifier = Modifier
                  .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                  .fillMaxWidth()
                  .testTag("class_dropdown"),
              )
              ExposedDropdownMenu(
                expanded = classMenuExpanded,
                onDismissRequest = { classMenuExpanded = false },
                containerColor = MaterialTheme.colorScheme.surface,
              ) {
                state.classes.forEach { schoolClass ->
                  val subjectCount = repository.subjectsForClass(schoolClass.id).size
                  val stageLabel = when (schoolClass.id) {
                    "class_1", "class_2", "class_3", "class_4", "class_5" -> "Primary"
                    "class_6", "class_7", "class_8" -> "Middle"
                    "class_9", "class_10" -> "Secondary"
                    else -> "Science · Commerce · Arts"
                  }
                  DropdownMenuItem(
                    text = {
                      Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                      ) {
                        Column(modifier = Modifier.weight(1f)) {
                          Text(
                            text = schoolClass.label,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = if (schoolClass.id == state.selectedClassId) {
                              FontWeight.Bold
                            } else {
                              FontWeight.Normal
                            },
                          )
                          Text(
                            text = "$stageLabel · $subjectCount subjects",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                          )
                        }
                        if (schoolClass.id == state.selectedClassId) {
                          Spacer(modifier = Modifier.width(8.dp))
                          Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp),
                          )
                        }
                      }
                    },
                    onClick = {
                      classMenuExpanded = false
                      onClassSelected(schoolClass.id)
                    },
                    modifier = Modifier.testTag("class_option_${schoolClass.id}"),
                  )
                }
              }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Subject Dropdown
            var subjectMenuExpanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
              expanded = subjectMenuExpanded,
              onExpandedChange = { subjectMenuExpanded = !subjectMenuExpanded },
              modifier = Modifier.fillMaxWidth(),
            ) {
              OutlinedTextField(
                value = selectedSubjectLabel,
                onValueChange = {},
                readOnly = true,
                singleLine = true,
                label = { Text(stringResource(R.string.label_subject)) },
                leadingIcon = {
                  Icon(
                    imageVector = Icons.Rounded.MenuBook,
                    contentDescription = stringResource(R.string.label_subject),
                    tint = MaterialTheme.colorScheme.secondary,
                  )
                },
                trailingIcon = {
                  ExposedDropdownMenuDefaults.TrailingIcon(expanded = subjectMenuExpanded)
                },
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                  focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                  unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                  focusedBorderColor = MaterialTheme.colorScheme.secondary,
                  unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                ),
                modifier = Modifier
                  .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                  .fillMaxWidth()
                  .testTag("subject_dropdown"),
              )
              ExposedDropdownMenu(
                expanded = subjectMenuExpanded,
                onDismissRequest = { subjectMenuExpanded = false },
                containerColor = MaterialTheme.colorScheme.surface,
              ) {
                DropdownMenuItem(
                  text = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                      Text(
                        text = stringResource(R.string.all_subjects),
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = if (state.selectedSubjectId == CurriculumRepository.ALL_SUBJECTS_ID) {
                          FontWeight.Bold
                        } else {
                          FontWeight.Normal
                        },
                      )
                      if (state.selectedSubjectId == CurriculumRepository.ALL_SUBJECTS_ID) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                          imageVector = Icons.Rounded.CheckCircle,
                          contentDescription = null,
                          tint = MaterialTheme.colorScheme.secondary,
                          modifier = Modifier.size(18.dp),
                        )
                      }
                    }
                  },
                  onClick = {
                    subjectMenuExpanded = false
                    onSubjectSelected(CurriculumRepository.ALL_SUBJECTS_ID)
                  },
                  modifier = Modifier.testTag("subject_option_all"),
                )
                state.availableSubjects.forEach { subject ->
                  DropdownMenuItem(
                    text = {
                      Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                          Text(
                            text = subject.name,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = if (subject.id == state.selectedSubjectId) {
                              FontWeight.Bold
                            } else {
                              FontWeight.Normal
                            },
                          )
                          Text(
                            text = subject.hindiHint,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                          )
                        }
                        if (subject.id == state.selectedSubjectId) {
                          Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp),
                          )
                        }
                      }
                    },
                    onClick = {
                      subjectMenuExpanded = false
                      onSubjectSelected(subject.id)
                    },
                    modifier = Modifier.testTag("subject_option_${subject.id}"),
                  )
                }
              }
            }
          }
        }
      }

      // Continue Reading Shortcut
      if (lastReadEntry != null) {
        val (book, chapter) = lastReadEntry
        item {
          Spacer(modifier = Modifier.height(16.dp))
          Card(
            onClick = { onChapterClicked(book.id, chapter.id) },
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 20.dp)
              .testTag("continue_reading_card"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp),
              ) {
                Box(contentAlignment = Alignment.Center) {
                  Icon(
                    imageVector = Icons.Rounded.GraphicEq,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp),
                  )
                }
              }
              Spacer(modifier = Modifier.width(12.dp))
              Column(modifier = Modifier.weight(1f)) {
                Text(
                  text = stringResource(R.string.continue_reading).uppercase(),
                  style = MaterialTheme.typography.labelSmall,
                  color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.78f),
                  fontWeight = FontWeight.Bold,
                )
                Text(
                  text = "Ch ${chapter.number}: ${chapter.title}",
                  style = MaterialTheme.typography.titleSmall,
                  color = MaterialTheme.colorScheme.onPrimaryContainer,
                  maxLines = 1,
                  overflow = TextOverflow.Ellipsis,
                )
                Text(
                  text = "${repository.classLabel(book.classId)} · ${book.title}",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f),
                )
              }
              Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = stringResource(R.string.continue_reading),
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
              )
            }
          }
        }
      }

      // Section Heading for Matching Books
      item {
        Spacer(modifier = Modifier.height(22.dp))
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Text(
            text = stringResource(R.string.matching_books),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground,
          )
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
          ) {
            Text(
              text = "${state.matchingBooks.size}",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
        }
        Spacer(modifier = Modifier.height(12.dp))
      }

      // Animated Book List
      item {
        AnimatedContent(
          targetState = state.matchingBooks,
          transitionSpec = { fadeIn() togetherWith fadeOut() },
          label = "books_transition",
        ) { books ->
          if (books.isEmpty()) {
            Card(
              modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
              shape = RoundedCornerShape(20.dp),
              colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
            ) {
              Column(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
              ) {
                Icon(
                  imageVector = Icons.Rounded.MenuBook,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.onSurfaceVariant,
                  modifier = Modifier.size(40.dp),
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                  text = stringResource(R.string.empty_books_title),
                  style = MaterialTheme.typography.titleMedium,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                  text = stringResource(R.string.empty_books_body),
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          } else {
            Column(
              modifier = Modifier.padding(horizontal = 20.dp),
              verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
              books.forEach { book ->
                val completedCount = book.chapters.count { it.id in state.completedChapterIds }
                BookShelfCard(
                  book = book,
                  classShortLabel = repository.classes.firstOrNull { it.id == book.classId }?.shortTag ?: "",
                  subjectLabel = repository.subjectName(book.subjectId),
                  completedCount = completedCount,
                  onClick = { onBookClicked(book.id) },
                )
              }
            }
          }
        }
      }

      // Saved / Bookmarked Chapters Quick Shelf
      if (bookmarkedEntries.isNotEmpty()) {
        item {
          Spacer(modifier = Modifier.height(24.dp))
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Icon(
              imageVector = Icons.Rounded.Bookmark,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.secondary,
              modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
              text = stringResource(R.string.quick_bookmarks),
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onBackground,
            )
          }
          Spacer(modifier = Modifier.height(10.dp))
          LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            items(bookmarkedEntries, key = { it.second.id }) { (book, chapter) ->
              Surface(
                onClick = { onChapterClicked(book.id, chapter.id) },
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.width(210.dp),
              ) {
                Column(modifier = Modifier.padding(14.dp)) {
                  Text(
                    text = "${repository.classLabel(book.classId)} · ${repository.subjectName(book.subjectId)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                  )
                  Spacer(modifier = Modifier.height(4.dp))
                  Text(
                    text = "Ch ${chapter.number}: ${chapter.title}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                  )
                }
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun BookShelfCard(
  book: Book,
  classShortLabel: String,
  subjectLabel: String,
  completedCount: Int,
  onClick: () -> Unit,
) {
  val total = book.chapters.size.coerceAtLeast(1)
  val progress = completedCount.toFloat() / total.toFloat()

  Card(
    onClick = onClick,
    modifier = Modifier
      .fillMaxWidth()
      .testTag("book_card_${book.id}"),
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(14.dp),
      verticalAlignment = Alignment.CenterVertically,
    ) {
      BookCoverArt(
        book = book,
        classShortLabel = classShortLabel,
        modifier = Modifier
          .width(96.dp)
          .height(128.dp),
      )
      Spacer(modifier = Modifier.width(16.dp))
      Column(modifier = Modifier.weight(1f)) {
        Surface(
          shape = RoundedCornerShape(8.dp),
          color = MaterialTheme.colorScheme.secondaryContainer,
        ) {
          Text(
            text = subjectLabel.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
          )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
          text = book.title,
          style = MaterialTheme.typography.titleLarge,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(3.dp))
        Text(
          text = book.subtitle,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.MenuBook,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(15.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = stringResource(R.string.chapters_count_format, book.chapters.size),
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
              imageVector = Icons.Rounded.Quiz,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.tertiary,
              modifier = Modifier.size(15.dp),
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
              text = stringResource(R.string.full_book_qa_label),
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
          progress = { progress },
          modifier = Modifier
            .fillMaxWidth()
            .height(6.dp)
            .clip(RoundedCornerShape(4.dp)),
          color = MaterialTheme.colorScheme.tertiary,
          trackColor = MaterialTheme.colorScheme.surfaceVariant,
          strokeCap = StrokeCap.Round,
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "$completedCount / ${book.chapters.size} completed",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.clickable(onClick = onClick),
          ) {
            Text(
              text = stringResource(R.string.open_book),
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.primary,
            )
            Spacer(modifier = Modifier.width(2.dp))
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(15.dp),
            )
          }
        }
      }
    }
  }
}
