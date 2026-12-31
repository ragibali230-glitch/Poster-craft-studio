package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val PosterCraftDarkColorScheme = darkColorScheme(
    primary = StudioVioletBright,
    onPrimary = StudioTextPrimary,
    primaryContainer = StudioViolet,
    onPrimaryContainer = StudioTextPrimary,
    secondary = StudioCyan,
    onSecondary = StudioBg,
    secondaryContainer = StudioPanel,
    onSecondaryContainer = StudioCyanBright,
    tertiary = StudioGold,
    onTertiary = StudioBg,
    background = StudioBg,
    onBackground = StudioTextPrimary,
    surface = StudioSurface,
    onSurface = StudioTextPrimary,
    surfaceVariant = StudioSurfaceElevated,
    onSurfaceVariant = StudioTextSecondary,
    outline = StudioBorder,
    outlineVariant = StudioBorderSubtle,
    error = StudioRose,
    onError = StudioTextPrimary,
)

private val PosterCraftShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(26.dp),
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = PosterCraftDarkColorScheme,
        typography = Typography,
        shapes = PosterCraftShapes,
        content = content,
    )
}
