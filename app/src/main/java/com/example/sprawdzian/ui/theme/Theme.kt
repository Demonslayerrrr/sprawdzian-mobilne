package com.example.sprawdzian.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    background = Background,
    surface = Surface,
    primary = Accent,
    secondary = AccentDark,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    onPrimary = Color.Black
)

@Composable
fun SprawdzianTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography = Typography(),
        content = content
    )
}
