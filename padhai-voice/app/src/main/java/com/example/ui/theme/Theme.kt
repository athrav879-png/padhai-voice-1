package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
  primary = ScholarIndigo,
  onPrimary = Color.White,
  primaryContainer = ScholarIndigoLight,
  onPrimaryContainer = OnScholarIndigoContainer,
  secondary = SaffronVoice,
  onSecondary = Color.White,
  secondaryContainer = SaffronVoiceLight,
  onSecondaryContainer = OnSaffronContainer,
  tertiary = SageTeal,
  onTertiary = Color.White,
  tertiaryContainer = SageTealLight,
  onTertiaryContainer = OnSageContainer,
  background = WarmIvory,
  onBackground = InkCharcoal,
  surface = CrispCream,
  onSurface = InkCharcoal,
  surfaceVariant = TintedParchment,
  onSurfaceVariant = InkMuted,
  surfaceContainerLowest = Color.White,
  surfaceContainerLow = CrispCream,
  surfaceContainer = TintedParchment,
  surfaceContainerHigh = Color(0xFFEAE1D4),
  surfaceContainerHighest = Color(0xFFE2D8C8),
  outline = Color(0xFFB5A998),
  outlineVariant = WarmDivider,
  error = CoralError,
  onError = Color.White,
  errorContainer = CoralErrorLight,
  onErrorContainer = OnCoralErrorContainer,
)

private val DarkColorScheme = darkColorScheme(
  primary = ScholarIndigoDark,
  onPrimary = OnScholarIndigoDark,
  primaryContainer = ScholarIndigoContainerDark,
  onPrimaryContainer = ScholarIndigoLight,
  secondary = SaffronVoiceDark,
  onSecondary = OnSaffronDark,
  secondaryContainer = SaffronContainerDark,
  onSecondaryContainer = SaffronVoiceLight,
  tertiary = SageTealDark,
  onTertiary = OnSageDark,
  tertiaryContainer = SageContainerDark,
  onTertiaryContainer = SageTealLight,
  background = DarkBg,
  onBackground = DarkInk,
  surface = DarkSurface,
  onSurface = DarkInk,
  surfaceVariant = DarkSurfaceVariant,
  onSurfaceVariant = DarkInkMuted,
  surfaceContainerLowest = Color(0xFF0F0D0C),
  surfaceContainerLow = Color(0xFF1A1714),
  surfaceContainer = DarkSurface,
  surfaceContainerHigh = DarkSurfaceVariant,
  surfaceContainerHighest = Color(0xFF36302A),
  outline = DarkOutline,
  outlineVariant = Color(0xFF342E28),
  error = Color(0xFFF2B8B5),
  onError = Color(0xFF601410),
  errorContainer = Color(0xFF7D221D),
  onErrorContainer = Color(0xFFFADBD9),
)

val AppShapes = Shapes(
  small = RoundedCornerShape(10.dp),
  medium = RoundedCornerShape(16.dp),
  large = RoundedCornerShape(22.dp),
  extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun PadhaiVoiceTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = AppTypography,
    shapes = AppShapes,
    content = content,
  )
}
