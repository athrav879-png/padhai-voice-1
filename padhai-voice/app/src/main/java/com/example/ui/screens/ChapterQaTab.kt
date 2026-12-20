package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.QuestionAnswer
import com.example.data.QuestionType
import com.example.ui.QaFilter
import com.example.ui.theme.ReadingFontFamily

@Composable
fun ChapterQaTab(
  allQuestions: List<QuestionAnswer>,
  filteredQuestions: List<QuestionAnswer>,
  activeFilter: QaFilter,
  expandedQaIds: Set<String>,
  selectedMcqAnswers: Map<String, Int>,
  activeVoiceItemId: String?,
  isSpeaking: Boolean,
  fontScale: Float,
  onFilterChange: (QaFilter) -> Unit,
  onToggleExpanded: (String) -> Unit,
  onSetAllExpanded: (Boolean) -> Unit,
  onSelectMcqOption: (String, Int) -> Unit,
  onListenQa: (String) -> Unit,
) {
  val mcqs = allQuestions.filter { it.type == QuestionType.MCQ }
  val correctCount = mcqs.count { mcq ->
    selectedMcqAnswers[mcq.id] == mcq.correctOptionIndex
  }
  val hasWrittenQuestions = filteredQuestions.any { it.type != QuestionType.MCQ }
  val allExpanded = hasWrittenQuestions && filteredQuestions
    .filter { it.type != QuestionType.MCQ }
    .all { it.id in expandedQaIds }

  LazyColumn(
    modifier = Modifier
      .fillMaxSize()
      .widthIn(max = 680.dp),
    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    // Filter Chips Row
    item(key = "qa_filters") {
      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        val chips = listOf(
          QaFilter.ALL to R.string.filter_all,
          QaFilter.SHORT to R.string.filter_short,
          QaFilter.LONG to R.string.filter_long,
          QaFilter.MCQ to R.string.filter_mcq,
        )
        items(chips) { (filter, resId) ->
          FilterChip(
            selected = activeFilter == filter,
            onClick = { onFilterChange(filter) },
            label = { Text(stringResource(resId)) },
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
              selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
            ),
            modifier = Modifier.testTag("qa_filter_${filter.name.lowercase()}"),
          )
        }
      }
    }

    // Score Banner + Expand/Collapse Control
    item(key = "qa_header_meta") {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        if (mcqs.isNotEmpty()) {
          Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.tertiaryContainer,
          ) {
            Text(
              text = stringResource(R.string.mcq_score_format, correctCount, mcqs.size),
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onTertiaryContainer,
              modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            )
          }
        } else {
          Spacer(modifier = Modifier.width(4.dp))
        }

        if (hasWrittenQuestions) {
          TextButton(
            onClick = { onSetAllExpanded(!allExpanded) },
            modifier = Modifier.testTag("qa_expand_all_button"),
          ) {
            Text(
              text = stringResource(if (allExpanded) R.string.collapse_all else R.string.expand_all),
              style = MaterialTheme.typography.labelMedium,
            )
          }
        }
      }
    }

    if (filteredQuestions.isEmpty()) {
      item(key = "qa_empty") {
        Box(
          modifier = Modifier
            .fillMaxWidth()
            .padding(32.dp),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = "No questions in this category yet.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    } else {
      itemsIndexed(filteredQuestions, key = { _, qa -> qa.id }) { index, qa ->
        val isActiveSpeaking = isSpeaking && activeVoiceItemId == qa.id
        if (qa.type == QuestionType.MCQ) {
          McqQuestionCard(
            number = index + 1,
            qa = qa,
            selectedIndex = selectedMcqAnswers[qa.id],
            isActiveSpeaking = isActiveSpeaking,
            fontScale = fontScale,
            onSelectOption = { optIdx -> onSelectMcqOption(qa.id, optIdx) },
            onListenClick = { onListenQa(qa.id) },
          )
        } else {
          ExpandableQaCard(
            number = index + 1,
            qa = qa,
            expanded = qa.id in expandedQaIds,
            isActiveSpeaking = isActiveSpeaking,
            fontScale = fontScale,
            onToggleExpanded = { onToggleExpanded(qa.id) },
            onListenClick = { onListenQa(qa.id) },
          )
        }
      }
    }

    item(key = "qa_bottom_spacer") {
      Spacer(modifier = Modifier.height(12.dp))
    }
  }
}

@Composable
private fun ExpandableQaCard(
  number: Int,
  qa: QuestionAnswer,
  expanded: Boolean,
  isActiveSpeaking: Boolean,
  fontScale: Float,
  onToggleExpanded: () -> Unit,
  onListenClick: () -> Unit,
) {
  val containerColor by animateColorAsState(
    targetValue = if (isActiveSpeaking) {
      MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
    } else {
      MaterialTheme.colorScheme.surface
    },
    label = "qa_card_bg",
  )

  Card(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("qa_card_${qa.id}"),
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = containerColor),
    border = BorderStroke(
      width = if (isActiveSpeaking) 2.dp else 1.dp,
      color = if (isActiveSpeaking) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant,
    ),
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .clickable(onClick = onToggleExpanded),
        verticalAlignment = Alignment.Top,
      ) {
        Surface(
          shape = CircleShape,
          color = MaterialTheme.colorScheme.primaryContainer,
          modifier = Modifier.size(30.dp),
        ) {
          Box(contentAlignment = Alignment.Center) {
            Text(
              text = "Q$number",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onPrimaryContainer,
              fontWeight = FontWeight.Bold,
            )
          }
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
          Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = MaterialTheme.colorScheme.surfaceVariant,
            ) {
              Text(
                text = qa.type.displayLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
              )
            }
            Text(
              text = qa.marks,
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.tertiary,
              fontWeight = FontWeight.SemiBold,
            )
          }
          Spacer(modifier = Modifier.height(6.dp))
          Text(
            text = qa.question,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
        Icon(
          imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
          contentDescription = if (expanded) "Collapse answer" else "Expand answer",
          tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }

      AnimatedVisibility(visible = expanded) {
        Column(modifier = Modifier.padding(top = 12.dp)) {
          Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(modifier = Modifier.padding(14.dp)) {
              Text(
                text = "Answer",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.tertiary,
                fontWeight = FontWeight.Bold,
              )
              Spacer(modifier = Modifier.height(6.dp))
              Text(
                text = qa.answer,
                fontFamily = ReadingFontFamily,
                fontSize = (15f * fontScale).sp,
                lineHeight = (24f * fontScale).sp,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }
          Spacer(modifier = Modifier.height(10.dp))
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
          ) {
            Surface(
              onClick = onListenClick,
              shape = RoundedCornerShape(12.dp),
              color = if (isActiveSpeaking) {
                MaterialTheme.colorScheme.secondary
              } else {
                MaterialTheme.colorScheme.secondaryContainer
              },
              modifier = Modifier
                .height(48.dp)
                .testTag("qa_listen_button_${qa.id}"),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 14.dp),
              ) {
                Icon(
                  imageVector = if (isActiveSpeaking) Icons.Rounded.GraphicEq else Icons.Rounded.VolumeUp,
                  contentDescription = stringResource(R.string.listen_qa),
                  tint = if (isActiveSpeaking) Color.White else MaterialTheme.colorScheme.onSecondaryContainer,
                  modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                  text = if (isActiveSpeaking) "Speaking…" else stringResource(R.string.listen_qa),
                  style = MaterialTheme.typography.labelLarge,
                  color = if (isActiveSpeaking) Color.White else MaterialTheme.colorScheme.onSecondaryContainer,
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun McqQuestionCard(
  number: Int,
  qa: QuestionAnswer,
  selectedIndex: Int?,
  isActiveSpeaking: Boolean,
  fontScale: Float,
  onSelectOption: (Int) -> Unit,
  onListenClick: () -> Unit,
) {
  val answered = selectedIndex != null
  val isCorrect = selectedIndex == qa.correctOptionIndex

  Card(
    modifier = Modifier
      .fillMaxWidth()
      .testTag("mcq_card_${qa.id}"),
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(
      containerColor = if (isActiveSpeaking) {
        MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
      } else {
        MaterialTheme.colorScheme.surface
      },
    ),
    border = BorderStroke(
      width = if (isActiveSpeaking) 2.dp else 1.dp,
      color = if (isActiveSpeaking) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant,
    ),
  ) {
    Column(modifier = Modifier.padding(16.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier.size(30.dp),
          ) {
            Box(contentAlignment = Alignment.Center) {
              Text(
                text = "Q$number",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                fontWeight = FontWeight.Bold,
              )
            }
          }
          Surface(
            shape = RoundedCornerShape(6.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
          ) {
            Text(
              text = "MCQ · ${qa.marks}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onPrimaryContainer,
              modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
            )
          }
        }
        Surface(
          onClick = onListenClick,
          shape = CircleShape,
          color = MaterialTheme.colorScheme.surfaceVariant,
          modifier = Modifier
            .size(48.dp)
            .testTag("qa_listen_button_${qa.id}"),
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = if (isActiveSpeaking) Icons.Rounded.GraphicEq else Icons.Rounded.VolumeUp,
              contentDescription = stringResource(R.string.listen_qa),
              tint = if (isActiveSpeaking) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(20.dp),
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(10.dp))
      Text(
        text = qa.question,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Spacer(modifier = Modifier.height(12.dp))

      qa.options.forEachIndexed { optIdx, optionText ->
        val isSelected = selectedIndex == optIdx
        val isRightOption = optIdx == qa.correctOptionIndex

        val bgColor = when {
          answered && isRightOption -> MaterialTheme.colorScheme.tertiaryContainer
          answered && isSelected && !isRightOption -> MaterialTheme.colorScheme.errorContainer
          else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        }
        val borderColor = when {
          answered && isRightOption -> MaterialTheme.colorScheme.tertiary
          answered && isSelected && !isRightOption -> MaterialTheme.colorScheme.error
          else -> MaterialTheme.colorScheme.outlineVariant
        }

        Surface(
          onClick = { onSelectOption(optIdx) },
          shape = RoundedCornerShape(12.dp),
          color = bgColor,
          border = BorderStroke(1.dp, borderColor),
          modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .testTag("mcq_option_${qa.id}_$optIdx"),
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "${('A' + optIdx)}.",
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.primary,
              modifier = Modifier.width(24.dp),
            )
            Text(
              text = optionText,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
              modifier = Modifier.weight(1f),
            )
            if (answered && isRightOption) {
              Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = "Correct",
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(20.dp),
              )
            } else if (answered && isSelected && !isRightOption) {
              Icon(
                imageVector = Icons.Rounded.Cancel,
                contentDescription = "Incorrect",
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(20.dp),
              )
            }
          }
        }
      }

      AnimatedVisibility(visible = answered) {
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = if (isCorrect) {
            MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
          } else {
            MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f)
          },
          modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),
        ) {
          Column(modifier = Modifier.padding(12.dp)) {
            Text(
              text = stringResource(
                if (isCorrect) R.string.correct_label else R.string.incorrect_label,
              ),
              style = MaterialTheme.typography.labelMedium,
              color = if (isCorrect) {
                MaterialTheme.colorScheme.onTertiaryContainer
              } else {
                MaterialTheme.colorScheme.onErrorContainer
              },
              fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
              text = "${stringResource(R.string.explanation_label)}: ${qa.answer}",
              fontFamily = ReadingFontFamily,
              fontSize = (14f * fontScale).sp,
              lineHeight = (21f * fontScale).sp,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }
    }
  }
}
