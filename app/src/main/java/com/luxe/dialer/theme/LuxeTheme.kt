package com.luxe.dialer.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

/** Exposes the raw [ThemeSpec] downstream so screens can read gradients/accent directly. */
val LocalThemeSpec = staticCompositionLocalOf { LuxeThemes.default }

/**
 * The theme engine entry point. Maps a [ThemeSpec] to a Material3 scheme and
 * publishes the spec via [LocalThemeSpec]. Everything under this is themed.
 */
@Composable
fun LuxeTheme(
    spec: ThemeSpec = LuxeThemes.default,
    content: @Composable () -> Unit,
) {
    val scheme = if (spec.isDark) {
        darkColorScheme(
            primary = spec.primary, onPrimary = spec.onPrimary,
            secondary = spec.secondary, onSecondary = spec.onPrimary,
            tertiary = spec.accent,
            background = spec.background, onBackground = spec.onSurface,
            surface = spec.surface, onSurface = spec.onSurface,
            surfaceVariant = spec.surfaceVariant, onSurfaceVariant = spec.onSurfaceVariant,
            outline = spec.outline, error = spec.error,
        )
    } else {
        lightColorScheme(
            primary = spec.primary, onPrimary = spec.onPrimary,
            secondary = spec.secondary, onSecondary = spec.onPrimary,
            tertiary = spec.accent,
            background = spec.background, onBackground = spec.onSurface,
            surface = spec.surface, onSurface = spec.onSurface,
            surfaceVariant = spec.surfaceVariant, onSurfaceVariant = spec.onSurfaceVariant,
            outline = spec.outline, error = spec.error,
        )
    }
    CompositionLocalProvider(LocalThemeSpec provides spec) {
        MaterialTheme(colorScheme = scheme, typography = LuxeTypography, content = content)
    }
}
