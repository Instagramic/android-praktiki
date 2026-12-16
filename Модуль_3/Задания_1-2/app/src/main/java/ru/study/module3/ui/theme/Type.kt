package ru.study.module3.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import ru.study.module3.R

private val roboto = FontFamily(Font(R.font.roboto_regular))
private val defaults = Typography()
val AppTypography = Typography(
    headlineMedium = defaults.headlineMedium.copy(fontFamily = roboto),
    titleMedium = defaults.titleMedium.copy(fontFamily = roboto),
    bodyMedium = defaults.bodyMedium.copy(fontFamily = roboto)
)
