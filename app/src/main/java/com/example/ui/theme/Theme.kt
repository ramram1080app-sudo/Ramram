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

private val DevotionalDarkScheme = darkColorScheme(
    primary = RadiantSaffron,
    onPrimary = Color(0xFF280B00),
    primaryContainer = Color(0xFF6B2600),
    onPrimaryContainer = SoftSaffronContainer,
    secondary = LuminousGold,
    onSecondary = Color(0xFF2B1B00),
    secondaryContainer = Color(0xFF533900),
    onSecondaryContainer = SoftGoldContainer,
    tertiary = Color(0xFFFFB4A1),
    onTertiary = Color(0xFF471107),
    background = DeepSanctum,
    onBackground = CreamText,
    surface = DarkCardSurface,
    onSurface = CreamText,
    surfaceVariant = DarkElevatedSurface,
    onSurfaceVariant = WarmGoldMuted,
    outline = OutlineWarmDark,
    outlineVariant = Color(0xFF432016),
    error = ErrorCrimsonLight,
    onError = Color(0xFF601410)
)

private val DevotionalLightScheme = lightColorScheme(
    primary = DeepSaffron,
    onPrimary = Color.White,
    primaryContainer = SoftSaffronContainer,
    onPrimaryContainer = OnSaffronContainer,
    secondary = AntiqueGold,
    onSecondary = Color.White,
    secondaryContainer = SoftGoldContainer,
    onSecondaryContainer = OnGoldContainer,
    tertiary = TempleMaroon,
    onTertiary = Color.White,
    background = WarmCream,
    onBackground = InkPrimary,
    surface = Color.White,
    onSurface = InkPrimary,
    surfaceVariant = SandalwoodSurface,
    onSurfaceVariant = InkMuted,
    outline = OutlineWarmLight,
    outlineVariant = WarmParchment,
    error = ErrorCrimson,
    onError = Color.White
)

val DevotionalShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun RamRamTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DevotionalDarkScheme else DevotionalLightScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = DevotionalShapes,
        content = content
    )
}
