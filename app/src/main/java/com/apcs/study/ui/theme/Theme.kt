package com.apcs.study.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class ApcsPalette(
    val paperBg: Color,
    val cardBg: Color,
    val codeBg: Color,
    val mujiRed: Color,
    val mujiRedSoft: Color,
    val inkPrimary: Color,
    val inkSecondary: Color,
    val inkMuted: Color,
    val hairline: Color,
    val softSurface: Color,
    val successGreen: Color,
    val successGreenSoft: Color,
    val amberText: Color,
    val amberSoft: Color
)

private val LightPalette = ApcsPalette(
    paperBg = Color(0xFFF8F7F4),
    cardBg = Color(0xFFFFFFFF),
    codeBg = Color(0xFFF3F1EC),
    mujiRed = Color(0xFF7F0019),
    mujiRedSoft = Color(0xFFF5EAEB),
    inkPrimary = Color(0xFF2B2B2B),
    inkSecondary = Color(0xFF6B6B6B),
    inkMuted = Color(0xFF9A9A9A),
    hairline = Color(0xFFE3DFD7),
    softSurface = Color(0xFFF1EFE9),
    successGreen = Color(0xFF2E6B4E),
    successGreenSoft = Color(0xFFEAF3EE),
    amberText = Color(0xFF8A5A00),
    amberSoft = Color(0xFFFBF3E4)
)

private val DarkPalette = ApcsPalette(
    paperBg = Color(0xFF181715),
    cardBg = Color(0xFF22201D),
    codeBg = Color(0xFF1B1917),
    mujiRed = Color(0xFFC84B5F),
    mujiRedSoft = Color(0xFF351F23),
    inkPrimary = Color(0xFFECE8E0),
    inkSecondary = Color(0xFFB3ACA1),
    inkMuted = Color(0xFF857E74),
    hairline = Color(0xFF37332D),
    softSurface = Color(0xFF2B2824),
    successGreen = Color(0xFF6BB891),
    successGreenSoft = Color(0xFF1D3027),
    amberText = Color(0xFFE0B05C),
    amberSoft = Color(0xFF332917)
)

val LocalApcsColors = staticCompositionLocalOf { LightPalette }
val LocalIsDarkTheme = staticCompositionLocalOf { false }

object ApcsColors {
    val PaperBg: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.paperBg
    val CardBg: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.cardBg
    val CodeBg: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.codeBg
    val MujiRed: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.mujiRed
    val MujiRedSoft: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.mujiRedSoft
    val InkPrimary: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.inkPrimary
    val InkSecondary: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.inkSecondary
    val InkMuted: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.inkMuted
    val Hairline: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.hairline
    val SoftSurface: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.softSurface
    val SuccessGreen: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.successGreen
    val SuccessGreenSoft: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.successGreenSoft
    val AmberText: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.amberText
    val AmberSoft: Color @Composable @ReadOnlyComposable get() = LocalApcsColors.current.amberSoft
}

private val ApcsLightColorScheme = lightColorScheme(
    primary = LightPalette.mujiRed,
    onPrimary = Color.White,
    background = LightPalette.paperBg,
    onBackground = LightPalette.inkPrimary,
    surface = LightPalette.cardBg,
    onSurface = LightPalette.inkPrimary,
    surfaceVariant = LightPalette.softSurface,
    onSurfaceVariant = LightPalette.inkSecondary,
    outline = LightPalette.hairline,
    outlineVariant = LightPalette.hairline
)

private val ApcsDarkColorScheme = darkColorScheme(
    primary = DarkPalette.mujiRed,
    onPrimary = Color.White,
    background = DarkPalette.paperBg,
    onBackground = DarkPalette.inkPrimary,
    surface = DarkPalette.cardBg,
    onSurface = DarkPalette.inkPrimary,
    surfaceVariant = DarkPalette.softSurface,
    onSurfaceVariant = DarkPalette.inkSecondary,
    outline = DarkPalette.hairline,
    outlineVariant = DarkPalette.hairline
)

@Composable
fun ApcsTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val palette = if (darkTheme) DarkPalette else LightPalette
    val colorScheme = if (darkTheme) ApcsDarkColorScheme else ApcsLightColorScheme
    CompositionLocalProvider(
        LocalApcsColors provides palette,
        LocalIsDarkTheme provides darkTheme
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            content = content
        )
    }
}
