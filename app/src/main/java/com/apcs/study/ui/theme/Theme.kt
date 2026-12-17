package com.apcs.study.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object ApcsColors {
    val PaperBg = Color(0xFFF8F7F4)
    val CardBg = Color(0xFFFFFFFF)
    val CodeBg = Color(0xFFF3F1EC)
    val MujiRed = Color(0xFF7F0019)
    val MujiRedSoft = Color(0xFFF5EAEB)
    val InkPrimary = Color(0xFF2B2B2B)
    val InkSecondary = Color(0xFF6B6B6B)
    val InkMuted = Color(0xFF9A9A9A)
    val Hairline = Color(0xFFE3DFD7)
    val SoftSurface = Color(0xFFF1EFE9)
    val SuccessGreen = Color(0xFF2E6B4E)
    val SuccessGreenSoft = Color(0xFFEAF3EE)
    val AmberText = Color(0xFF8A5A00)
    val AmberSoft = Color(0xFFFBF3E4)
}

private val ApcsColorScheme = lightColorScheme(
    primary = ApcsColors.MujiRed,
    onPrimary = Color.White,
    background = ApcsColors.PaperBg,
    onBackground = ApcsColors.InkPrimary,
    surface = ApcsColors.CardBg,
    onSurface = ApcsColors.InkPrimary,
    surfaceVariant = ApcsColors.SoftSurface,
    onSurfaceVariant = ApcsColors.InkSecondary,
    outline = ApcsColors.Hairline
)

@Composable
fun ApcsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ApcsColorScheme,
        content = content
    )
}
