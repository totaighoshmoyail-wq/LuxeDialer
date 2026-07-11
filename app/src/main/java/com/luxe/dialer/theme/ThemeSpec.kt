package com.luxe.dialer.theme

import androidx.compose.ui.graphics.Color

/**
 * A single luxury theme, expressed as pure data. The [ThemeEngine] / [LuxeTheme]
 * composable maps this onto a Material3 ColorScheme, so adding an 11th theme is
 * just adding one more [ThemeSpec] to [LuxeThemes.all].
 */
data class ThemeSpec(
    val id: String,
    val displayName: String,
    val isDark: Boolean,
    val primary: Color,
    val onPrimary: Color,
    val secondary: Color,
    val accent: Color,          // the "luxury" metallic (gold/copper/platinum...)
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val onSurface: Color,
    val onSurfaceVariant: Color,
    val outline: Color,
    val error: Color = Color(0xFFCF6679),
    /** Two-stop gradient used for call screens / hero surfaces. */
    val gradient: List<Color>,
)
