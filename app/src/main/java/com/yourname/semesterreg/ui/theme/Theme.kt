package com.yourname.semesterreg.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary = Gold,
    onPrimary = DarkBackground,
    secondary = CardCoral,
    onSecondary = TextWhite,
    tertiary = GoldDark,
    background = DarkBackground,
    onBackground = TextWhite,
    surface = DarkSurface,
    onSurface = TextWhite,
    surfaceVariant = DarkCard,
    onSurfaceVariant = TextLightGray,
    error = ButtonRed,
    onError = TextWhite,
    outline = TextDarkGray
)

@Composable
fun SemesterRegTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography = AppTypography,
        content = content
    )
}
