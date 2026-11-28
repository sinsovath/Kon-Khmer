package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class IceScreamExtendedColors(
  val primaryFixed: Color,
  val primaryFixedDim: Color,
  val onPrimaryFixed: Color,
  val secondaryFixed: Color,
  val secondaryFixedDim: Color,
  val onSecondaryFixed: Color,
  val tertiaryFixed: Color,
  val tertiaryFixedDim: Color,
  val onTertiaryFixed: Color,
  val surfaceContainerLowest: Color,
  val surfaceContainerLow: Color,
  val surfaceContainer: Color,
  val surfaceContainerHigh: Color,
  val surfaceContainerHighest: Color,
)

val LightExtendedColors = IceScreamExtendedColors(
  primaryFixed = PrimaryFixed,
  primaryFixedDim = PrimaryFixedDim,
  onPrimaryFixed = OnPrimaryFixed,
  secondaryFixed = SecondaryFixed,
  secondaryFixedDim = SecondaryFixedDim,
  onSecondaryFixed = OnSecondaryFixed,
  tertiaryFixed = TertiaryFixed,
  tertiaryFixedDim = TertiaryFixedDim,
  onTertiaryFixed = OnTertiaryFixed,
  surfaceContainerLowest = SurfaceContainerLowest,
  surfaceContainerLow = SurfaceContainerLow,
  surfaceContainer = SurfaceContainer,
  surfaceContainerHigh = SurfaceContainerHigh,
  surfaceContainerHighest = SurfaceContainerHighest,
)

val DarkExtendedColors = IceScreamExtendedColors(
  primaryFixed = Color(0xFF590027),
  primaryFixedDim = Color(0xFF8F0043),
  onPrimaryFixed = Color(0xFFFFD9E0),
  secondaryFixed = Color(0xFF4B3000),
  secondaryFixedDim = Color(0xFF6B4500),
  onSecondaryFixed = Color(0xFFFFDDB4),
  tertiaryFixed = Color(0xFF003B2C),
  tertiaryFixedDim = Color(0xFF00513E),
  onTertiaryFixed = Color(0xFF74FAD0),
  surfaceContainerLowest = Color(0xFF1F1217),
  surfaceContainerLow = Color(0xFF2B1921),
  surfaceContainer = Color(0xFF352029),
  surfaceContainerHigh = Color(0xFF422933),
  surfaceContainerHighest = Color(0xFF4F323E),
)

val LocalIceScreamColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
  primary = Primary,
  onPrimary = OnPrimary,
  primaryContainer = PrimaryContainer,
  onPrimaryContainer = OnPrimaryContainer,
  secondary = Secondary,
  onSecondary = OnSecondary,
  secondaryContainer = SecondaryContainer,
  onSecondaryContainer = OnSecondaryContainer,
  tertiary = Tertiary,
  onTertiary = OnTertiary,
  tertiaryContainer = TertiaryContainer,
  onTertiaryContainer = OnTertiaryContainer,
  background = Background,
  onBackground = OnBackground,
  surface = Surface,
  onSurface = OnSurface,
  surfaceVariant = SurfaceVariant,
  onSurfaceVariant = OnSurfaceVariant,
  surfaceContainerLowest = SurfaceContainerLowest,
  surfaceContainerLow = SurfaceContainerLow,
  surfaceContainer = SurfaceContainer,
  surfaceContainerHigh = SurfaceContainerHigh,
  surfaceContainerHighest = SurfaceContainerHighest,
  surfaceDim = SurfaceDim,
  surfaceBright = SurfaceBright,
  outline = Outline,
  outlineVariant = OutlineVariant,
  error = Error,
  onError = OnError,
  errorContainer = ErrorContainer,
  onErrorContainer = OnErrorContainer,
  inverseSurface = InverseSurface,
  inverseOnSurface = InverseOnSurface,
  inversePrimary = InversePrimary,
)

private val DarkColorScheme = darkColorScheme(
  primary = PrimaryFixedDim,
  onPrimary = OnPrimaryFixed,
  primaryContainer = PrimaryContainer,
  onPrimaryContainer = OnPrimary,
  secondary = SecondaryFixedDim,
  onSecondary = OnSecondaryFixed,
  secondaryContainer = SecondaryContainer,
  onSecondaryContainer = OnSecondaryFixed,
  tertiary = TertiaryFixedDim,
  onTertiary = OnTertiaryFixed,
  tertiaryContainer = TertiaryContainer,
  onTertiaryContainer = OnTertiary,
  background = Color(0xFF1A0F14),
  onBackground = Color(0xFFFFECF1),
  surface = Color(0xFF1A0F14),
  onSurface = Color(0xFFFFECF1),
  surfaceVariant = Color(0xFF4F323E),
  onSurfaceVariant = Color(0xFFE1BEC4),
  surfaceContainerLowest = Color(0xFF1F1217),
  surfaceContainerLow = Color(0xFF2B1921),
  surfaceContainer = Color(0xFF352029),
  surfaceContainerHigh = Color(0xFF422933),
  surfaceContainerHighest = Color(0xFF4F323E),
  outline = Color(0xFFB5949B),
  outlineVariant = Color(0xFF594046),
  error = Color(0xFFFFB4AB),
  onError = Color(0xFF690005),
)

val IceScreamShapes = Shapes(
  small = RoundedCornerShape(12.dp),
  medium = RoundedCornerShape(16.dp),
  large = RoundedCornerShape(24.dp),
  extraLarge = RoundedCornerShape(32.dp),
)

@Composable
fun IceScreamTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
  val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

  CompositionLocalProvider(LocalIceScreamColors provides extendedColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = IceScreamTypography,
      shapes = IceScreamShapes,
      content = content,
    )
  }
}

val MaterialTheme.iceScreamColors: IceScreamExtendedColors
  @Composable get() = LocalIceScreamColors.current
