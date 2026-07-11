# Theming & Styles

## Add a new theme
1. Add a `ThemeSpec` in `theme/LuxeThemes.kt`.
2. Append it to `LuxeThemes.all`.
That's it — it appears in Settings and applies app-wide.

```kotlin
val ChampagneNoir = ThemeSpec(
    id = "champagne_noir", displayName = "Champagne Noir", isDark = true,
    primary = Color(0xFFEAD6A6), onPrimary = Color(0xFF1B1608),
    secondary = Color(0xFFC9A94E), accent = Color(0xFFFBEFC7),
    background = Color(0xFF0A0A0A), surface = Color(0xFF161512),
    surfaceVariant = Color(0xFF23211B), onSurface = Color(0xFFF3EEDD),
    onSurfaceVariant = Color(0xFFB6AE97), outline = Color(0xFF3A362B),
    gradient = listOf(Color(0xFF0A0A0A), Color(0xFF2A2313)),
)
```

## Add a dial-pad style
Add a `DialPadStyle` in `theme/DialPadStyles.kt` (pick `KeyShape` + `KeyFill` +
sizing) and append to `.all`. `DialPad` already knows how to render every
shape/fill combination.

## Add a call-screen style
Add a `CallScreenStyle` in `theme/CallScreenStyles.kt` choosing an `AvatarStyle`,
`ControlLayout`, and `CallBackground`, then append to `.all`.

## Design tokens reference
| Token | Meaning |
|-------|---------|
| `primary` | main brand action color (call button, active chip) |
| `accent` | the metallic luxury highlight (gold/copper/platinum) |
| `gradient` | 2-stop hero/background gradient |
| `surfaceVariant` | dial-pad key fill / chip background |
| `outline` | borders on outline/minimal styles |
