package com.example.ui.theme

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

private val CyberDarkColorScheme = darkColorScheme(
    primary = ElectricCyan,
    onPrimary = Color(0xFF02131D),
    primaryContainer = Color(0xFF0C2D48),
    onPrimaryContainer = Color(0xFF8BE9FF),
    secondary = CyberBlue,
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFF152A54),
    onSecondaryContainer = Color(0xFFBFDBFE),
    tertiary = CyberViolet,
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFF281D4D),
    onTertiaryContainer = Color(0xFFDDD6FE),
    background = CyberBgDark,
    onBackground = CyberTextPrimaryDark,
    surface = CyberSurfaceDark,
    onSurface = CyberTextPrimaryDark,
    surfaceVariant = CyberCardDark,
    onSurfaceVariant = CyberTextSecondaryDark,
    surfaceContainerLowest = CyberBgDark,
    surfaceContainerLow = CyberSurfaceDark,
    surfaceContainer = CyberCardDark,
    surfaceContainerHigh = CyberCardElevatedDark,
    surfaceContainerHighest = Color(0xFF1D2E54),
    outline = CyberBorderDark,
    outlineVariant = Color(0xFF172540),
    error = CyberDanger,
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFF3E1419),
    onErrorContainer = Color(0xFFFCA5A5),
)

private val CyberLightColorScheme = lightColorScheme(
    primary = ElectricCyanDeep,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD6F1FF),
    onPrimaryContainer = Color(0xFF063A59),
    secondary = CyberBlueDeep,
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDBEAFE),
    onSecondaryContainer = Color(0xFF1E3A8A),
    tertiary = CyberVioletDeep,
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFEDE9FE),
    onTertiaryContainer = Color(0xFF4C1D95),
    background = CyberBgLight,
    onBackground = CyberTextPrimaryLight,
    surface = CyberSurfaceLight,
    onSurface = CyberTextPrimaryLight,
    surfaceVariant = CyberCardElevatedLight,
    onSurfaceVariant = CyberTextSecondaryLight,
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = CyberCardLight,
    surfaceContainer = Color(0xFFEEF4FC),
    surfaceContainerHigh = CyberCardElevatedLight,
    surfaceContainerHighest = Color(0xFFE1EBF8),
    outline = CyberBorderLight,
    outlineVariant = Color(0xFFE2E8F0),
    error = CyberDangerDark,
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFF991B1B),
)

@Immutable
data class CyberExtendedColors(
    val safe: Color,
    val safeContainer: Color,
    val warning: Color,
    val warningContainer: Color,
    val danger: Color,
    val dangerContainer: Color,
    val glassBorder: Color,
    val glassFill: Color,
    val glowCyan: Color,
)

private val DarkExtendedColors = CyberExtendedColors(
    safe = CyberSafe,
    safeContainer = Color(0xFF0A2E25),
    warning = CyberWarning,
    warningContainer = Color(0xFF3A280A),
    danger = CyberDanger,
    dangerContainer = Color(0xFF3B151A),
    glassBorder = Color(0x3300D4FF),
    glassFill = Color(0xCC111C34),
    glowCyan = Color(0x2800D4FF),
)

private val LightExtendedColors = CyberExtendedColors(
    safe = CyberSafeDark,
    safeContainer = Color(0xFFD1FAE5),
    warning = CyberWarningDark,
    warningContainer = Color(0xFFFEF3C7),
    danger = CyberDangerDark,
    dangerContainer = Color(0xFFFEE2E2),
    glassBorder = Color(0x330284C7),
    glassFill = Color(0xE6FFFFFF),
    glowCyan = Color(0x1A0284C7),
)

val LocalCyberColors = staticCompositionLocalOf { DarkExtendedColors }

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun CyberShieldTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) CyberDarkColorScheme else CyberLightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalCyberColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}

object CyberTheme {
    val colors: CyberExtendedColors
        @Composable get() = LocalCyberColors.current
}
