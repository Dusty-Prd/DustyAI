package com.dustyai.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DustyDarkColorScheme = darkColorScheme(
    primary = DustyColors.PurplePrimary,
    onPrimary = DustyColors.TextPrimary,
    primaryContainer = DustyColors.BackgroundSecondary,
    onPrimaryContainer = DustyColors.PurpleAccent,
    secondary = DustyColors.PurpleSecondary,
    onSecondary = DustyColors.TextPrimary,
    secondaryContainer = DustyColors.GlassCardFill,
    onSecondaryContainer = DustyColors.TextSecondary,
    tertiary = DustyColors.PurpleAccent,
    onTertiary = DustyColors.BackgroundPrimary,
    background = DustyColors.BackgroundPrimary,
    onBackground = DustyColors.TextPrimary,
    surface = DustyColors.BackgroundPrimary,
    onSurface = DustyColors.TextPrimary,
    surfaceVariant = DustyColors.BackgroundSecondary,
    onSurfaceVariant = DustyColors.TextSecondary,
    surfaceContainerLowest = DustyColors.BackgroundPrimary,
    surfaceContainerLow = DustyColors.BackgroundSecondary,
    surfaceContainer = DustyColors.GlassCardFill,
    surfaceContainerHigh = DustyColors.GlassCardElevated,
    surfaceContainerHighest = DustyColors.GlassCardElevated,
    outline = DustyColors.GlassBorder,
    outlineVariant = DustyColors.GlassSubtleHighlight,
    error = DustyColors.Error,
    onError = DustyColors.BackgroundPrimary
)

@Composable
fun DustyAiTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DustyDarkColorScheme,
        typography = DustyTypography,
        content = content
    )
}
