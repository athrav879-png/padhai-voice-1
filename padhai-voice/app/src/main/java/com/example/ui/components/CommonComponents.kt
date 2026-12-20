package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.Book
import com.example.voice.VoiceQueueMode
import com.example.voice.VoiceStatus
import com.example.voice.VoiceUiState
import java.util.Locale

@Composable
fun BookCoverArt(
  book: Book,
  classShortLabel: String,
  modifier: Modifier = Modifier,
) {
  Box(
    modifier = modifier
      .clip(RoundedCornerShape(14.dp))
      .shadow(elevation = 6.dp, shape = RoundedCornerShape(14.dp), clip = false),
  ) {
    Image(
      painter = painterResource(id = book.coverArt.resId),
      contentDescription = "${book.title} cover artwork",
      contentScale = ContentScale.Crop,
      modifier = Modifier.fillMaxSize(),
    )
    Box(
      modifier = Modifier
        .fillMaxSize()
        .background(
          Brush.verticalGradient(
            colors = listOf(Color.Black.copy(alpha = 0.08f), Color.Black.copy(alpha = 0.62f)),
          ),
        ),
    )
    Surface(
      color = Color.Black.copy(alpha = 0.45f),
      shape = RoundedCornerShape(8.dp),
      modifier = Modifier
        .align(Alignment.TopStart)
        .padding(8.dp),
    ) {
      Text(
        text = classShortLabel,
        style = MaterialTheme.typography.labelSmall,
        color = Color.White,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
      )
    }
    Text(
      text = book.title,
      style = MaterialTheme.typography.labelMedium,
      color = Color.White,
      fontWeight = FontWeight.Bold,
      maxLines = 2,
      overflow = TextOverflow.Ellipsis,
      lineHeight = 14.sp,
      modifier = Modifier
        .align(Alignment.BottomStart)
        .padding(8.dp),
    )
  }
}

@Composable
fun VoiceEqualizerBars(
  isAnimating: Boolean,
  barColor: Color,
  modifier: Modifier = Modifier,
) {
  val transition = rememberInfiniteTransition(label = "voice_bars")
  val b1 by transition.animateFloat(
    initialValue = 0.3f,
    targetValue = 1.0f,
    animationSpec = infiniteRepeatable(tween(420, easing = LinearEasing), RepeatMode.Reverse),
    label = "bar1",
  )
  val b2 by transition.animateFloat(
    initialValue = 0.85f,
    targetValue = 0.25f,
    animationSpec = infiniteRepeatable(tween(340, easing = LinearEasing), RepeatMode.Reverse),
    label = "bar2",
  )
  val b3 by transition.animateFloat(
    initialValue = 0.4f,
    targetValue = 0.95f,
    animationSpec = infiniteRepeatable(tween(500, easing = LinearEasing), RepeatMode.Reverse),
    label = "bar3",
  )
  val heights = if (isAnimating) listOf(b1, b2, b3) else listOf(0.35f, 0.65f, 0.4f)

  Row(
    modifier = modifier.height(20.dp),
    horizontalArrangement = Arrangement.spacedBy(3.dp),
    verticalAlignment = Alignment.CenterVertically,
  ) {
    heights.forEach { fraction ->
      Box(
        modifier = Modifier
          .width(3.dp)
          .height((6 + (14 * fraction)).dp)
          .clip(RoundedCornerShape(2.dp))
          .background(barColor),
      )
    }
  }
}

@Composable
fun VoiceAssistantDock(
  voiceState: VoiceUiState,
  onPlayPause: () -> Unit,
  onPrevious: () -> Unit,
  onNext: () -> Unit,
  onStop: () -> Unit,
  onCycleSpeed: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val statusText = when (voiceState.status) {
    VoiceStatus.INITIALIZING -> stringResource(R.string.voice_initializing)
    VoiceStatus.UNAVAILABLE -> stringResource(R.string.voice_unavailable)
    VoiceStatus.READY -> stringResource(R.string.voice_ready)
    VoiceStatus.PAUSED -> stringResource(R.string.voice_paused)
    VoiceStatus.FINISHED -> stringResource(R.string.voice_finished)
    VoiceStatus.PLAYING -> {
      val currentNum = (voiceState.activeIndex + 1).coerceAtLeast(1)
      val total = voiceState.totalItems.coerceAtLeast(1)
      if (voiceState.mode == VoiceQueueMode.CHAPTER_SECTIONS) {
        stringResource(R.string.voice_reading_section, currentNum, total)
      } else {
        stringResource(R.string.voice_reading_qa, currentNum, total)
      }
    }
  }

  Surface(
    modifier = modifier
      .fillMaxWidth()
      .navigationBarsPadding()
      .padding(horizontal = 16.dp, vertical = 10.dp),
    shape = RoundedCornerShape(24.dp),
    color = MaterialTheme.colorScheme.primary,
    contentColor = MaterialTheme.colorScheme.onPrimary,
    shadowElevation = 10.dp,
    tonalElevation = 6.dp,
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          shape = CircleShape,
          color = if (voiceState.isSpeaking) {
            MaterialTheme.colorScheme.secondary
          } else {
            MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.16f)
          },
          modifier = Modifier.size(36.dp),
        ) {
          Box(contentAlignment = Alignment.Center) {
            if (voiceState.isSpeaking) {
              VoiceEqualizerBars(isAnimating = true, barColor = Color.White)
            } else {
              Icon(
                imageVector = Icons.Rounded.GraphicEq,
                contentDescription = stringResource(R.string.voice_assistant_title),
                tint = Color.White,
                modifier = Modifier.size(20.dp),
              )
            }
          }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Text(
              text = stringResource(R.string.voice_assistant_title),
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.onPrimary,
              maxLines = 1,
            )
            Surface(
              shape = RoundedCornerShape(6.dp),
              color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.85f),
            ) {
              Text(
                text = "हिंदी",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
              )
            }
          }
          val displayStatus = if (
            voiceState.status != VoiceStatus.INITIALIZING &&
            !voiceState.isHindiVoiceInstalled
          ) {
            stringResource(R.string.voice_hindi_missing)
          } else {
            statusText
          }
          Text(
            text = displayStatus,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
        }
        Surface(
          onClick = onCycleSpeed,
          shape = RoundedCornerShape(12.dp),
          color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.16f),
          modifier = Modifier.testTag("voice_speed_button"),
        ) {
          Box(
            modifier = Modifier
              .height(48.dp)
              .padding(horizontal = 12.dp),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = String.format(Locale.US, "%.2gx", voiceState.speechRate),
              style = MaterialTheme.typography.labelLarge,
              color = Color.White,
            )
          }
        }
      }

      Spacer(modifier = Modifier.height(6.dp))

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        IconButton(
          onClick = onPrevious,
          enabled = voiceState.activeIndex > 0,
          modifier = Modifier.testTag("voice_prev_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.SkipPrevious,
            contentDescription = stringResource(R.string.prev_section_cd),
            tint = if (voiceState.activeIndex > 0) Color.White else Color.White.copy(alpha = 0.35f),
            modifier = Modifier.size(26.dp),
          )
        }

        FilledIconButton(
          onClick = onPlayPause,
          enabled = voiceState.status != VoiceStatus.UNAVAILABLE,
          shape = CircleShape,
          colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = Color.White,
          ),
          modifier = Modifier
            .size(54.dp)
            .testTag("voice_play_pause_button"),
        ) {
          Icon(
            imageVector = if (voiceState.isSpeaking) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
            contentDescription = stringResource(
              if (voiceState.isSpeaking) R.string.pause_cd else R.string.play_cd,
            ),
            modifier = Modifier.size(30.dp),
          )
        }

        IconButton(
          onClick = onNext,
          enabled = voiceState.totalItems > 0 && voiceState.activeIndex < voiceState.totalItems - 1,
          modifier = Modifier.testTag("voice_next_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.SkipNext,
            contentDescription = stringResource(R.string.next_section_cd),
            tint = if (voiceState.totalItems > 0 && voiceState.activeIndex < voiceState.totalItems - 1) {
              Color.White
            } else {
              Color.White.copy(alpha = 0.35f)
            },
            modifier = Modifier.size(26.dp),
          )
        }

        IconButton(
          onClick = onStop,
          enabled = voiceState.isSpeaking || voiceState.status == VoiceStatus.PAUSED,
          modifier = Modifier.testTag("voice_stop_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.Stop,
            contentDescription = stringResource(R.string.stop_cd),
            tint = if (voiceState.isSpeaking || voiceState.status == VoiceStatus.PAUSED) {
              Color.White
            } else {
              Color.White.copy(alpha = 0.35f)
            },
            modifier = Modifier.size(24.dp),
          )
        }
      }
    }
  }
}
