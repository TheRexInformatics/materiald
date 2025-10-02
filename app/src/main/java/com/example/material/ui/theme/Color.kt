package com.example.material.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme

val Primary = Color(0xFF3A7AFE)
val Secundary = Color(0xFF00C2A8)
val BackgroundLight = Color (0xFFF7F9FC)
val BackgroundDark = Color (0xFF121212)

val LightColors = lightColorScheme(
    primary = Primary,
    secondary = Secundary,
    background = BackgroundLight,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF111318),
    onSurface = Color(0xFF111318)
)


val DarkColors = darkColorScheme(
    primary = Primary,
    secondary = Secundary,
    background = BackgroundLight,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFFEAEAEA),
    onSurface = Color(0xFFEAEAEA)
)