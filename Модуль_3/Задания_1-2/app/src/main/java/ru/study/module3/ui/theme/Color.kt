package ru.study.module3.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val LightColors = lightColorScheme(
    primary = Color(0xFF226957), background = Color(0xFFF6FBF7),
    surface = Color(0xFFF6FBF7), surfaceContainerHighest = Color(0xFFE0EBE5),
    onSurface = Color(0xFF17221D), onSurfaceVariant = Color(0xFF35483E)
)
val DarkColors = darkColorScheme(
    primary = Color(0xFF91D6BA), background = Color(0xFF101B16),
    surface = Color(0xFF101B16), surfaceContainerHighest = Color(0xFF293B31),
    onSurface = Color(0xFFDEEBE2), onSurfaceVariant = Color(0xFFBDCEC2)
)
