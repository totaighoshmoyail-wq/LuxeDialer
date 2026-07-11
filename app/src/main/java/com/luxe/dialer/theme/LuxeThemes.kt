package com.luxe.dialer.theme

import androidx.compose.ui.graphics.Color

/** The catalogue of 10 luxury themes. Order here is the order shown in Settings. */
object LuxeThemes {

    val RoyalObsidian = ThemeSpec(
        id = "royal_obsidian", displayName = "Royal Obsidian", isDark = true,
        primary = Color(0xFFD4AF37), onPrimary = Color(0xFF1A1400),
        secondary = Color(0xFFB8860B), accent = Color(0xFFF5D97A),
        background = Color(0xFF0B0B0F), surface = Color(0xFF15151C),
        surfaceVariant = Color(0xFF20202B), onSurface = Color(0xFFF3EFE0),
        onSurfaceVariant = Color(0xFFB9B4A3), outline = Color(0xFF3A3A46),
        gradient = listOf(Color(0xFF0B0B0F), Color(0xFF2A2416)),
    )

    val MidnightSapphire = ThemeSpec(
        id = "midnight_sapphire", displayName = "Midnight Sapphire", isDark = true,
        primary = Color(0xFF6FA8FF), onPrimary = Color(0xFF00204D),
        secondary = Color(0xFF9DC2FF), accent = Color(0xFFCBD5E1),
        background = Color(0xFF060B18), surface = Color(0xFF0E1730),
        surfaceVariant = Color(0xFF16223F), onSurface = Color(0xFFE7EEFB),
        onSurfaceVariant = Color(0xFFA9B6CE), outline = Color(0xFF2A3A5C),
        gradient = listOf(Color(0xFF060B18), Color(0xFF14294F)),
    )

    val EmeraldEmpire = ThemeSpec(
        id = "emerald_empire", displayName = "Emerald Empire", isDark = true,
        primary = Color(0xFF34D399), onPrimary = Color(0xFF00251A),
        secondary = Color(0xFFD4AF37), accent = Color(0xFFF5D97A),
        background = Color(0xFF04120C), surface = Color(0xFF0A2018),
        surfaceVariant = Color(0xFF123024), onSurface = Color(0xFFE6F5EE),
        onSurfaceVariant = Color(0xFFA6C7B8), outline = Color(0xFF1F4536),
        gradient = listOf(Color(0xFF04120C), Color(0xFF0E3527)),
    )

    val CrimsonVelvet = ThemeSpec(
        id = "crimson_velvet", displayName = "Crimson Velvet", isDark = true,
        primary = Color(0xFFE0A96D), onPrimary = Color(0xFF2A0E0E),
        secondary = Color(0xFFF5D97A), accent = Color(0xFFFFE3B3),
        background = Color(0xFF160406), surface = Color(0xFF2A0A0E),
        surfaceVariant = Color(0xFF3D1218), onSurface = Color(0xFFF7E7DE),
        onSurfaceVariant = Color(0xFFCFA9A2), outline = Color(0xFF5A2029),
        gradient = listOf(Color(0xFF160406), Color(0xFF4A1018)),
    )

    val AmethystLuxe = ThemeSpec(
        id = "amethyst_luxe", displayName = "Amethyst Luxe", isDark = true,
        primary = Color(0xFFC4A7FF), onPrimary = Color(0xFF23124D),
        secondary = Color(0xFFE0D4FF), accent = Color(0xFFD9D9E3),
        background = Color(0xFF0D0716), surface = Color(0xFF181029),
        surfaceVariant = Color(0xFF241A3D), onSurface = Color(0xFFEEE8FB),
        onSurfaceVariant = Color(0xFFB6A9CE), outline = Color(0xFF3A2C5C),
        gradient = listOf(Color(0xFF0D0716), Color(0xFF2C1B52)),
    )

    val OnyxCopper = ThemeSpec(
        id = "onyx_copper", displayName = "Onyx Copper", isDark = true,
        primary = Color(0xFFC87F4A), onPrimary = Color(0xFF201007),
        secondary = Color(0xFFE0A96D), accent = Color(0xFFF0C9A0),
        background = Color(0xFF0C0C0D), surface = Color(0xFF181717),
        surfaceVariant = Color(0xFF242121), onSurface = Color(0xFFF1EBE6),
        onSurfaceVariant = Color(0xFFB8ADA3), outline = Color(0xFF3B3634),
        gradient = listOf(Color(0xFF0C0C0D), Color(0xFF2E1E12)),
    )

    val TrafficRoyale = ThemeSpec( // Navy / Gold / Maroon — Traffic Gastropub palette
        id = "traffic_royale", displayName = "Traffic Royale", isDark = true,
        primary = Color(0xFFD4AF37), onPrimary = Color(0xFF10182E),
        secondary = Color(0xFF8C1D2C), accent = Color(0xFFF5D97A),
        background = Color(0xFF0A1226), surface = Color(0xFF12203E),
        surfaceVariant = Color(0xFF1B2C4F), onSurface = Color(0xFFF3EFE0),
        onSurfaceVariant = Color(0xFFB6C0D6), outline = Color(0xFF3A2A2E),
        gradient = listOf(Color(0xFF0A1226), Color(0xFF3A1420)),
    )

    val PlatinumFrost = ThemeSpec(
        id = "platinum_frost", displayName = "Platinum Frost", isDark = false,
        primary = Color(0xFF3F5B78), onPrimary = Color(0xFFFFFFFF),
        secondary = Color(0xFF8B97A5), accent = Color(0xFFB0BAC6),
        background = Color(0xFFF4F6F9), surface = Color(0xFFFFFFFF),
        surfaceVariant = Color(0xFFE6EAF0), onSurface = Color(0xFF161C24),
        onSurfaceVariant = Color(0xFF52606E), outline = Color(0xFFCBD2DB),
        gradient = listOf(Color(0xFFF4F6F9), Color(0xFFDDE4EC)),
    )

    val RoseQuartz = ThemeSpec(
        id = "rose_quartz", displayName = "Rose Quartz", isDark = false,
        primary = Color(0xFFB76E79), onPrimary = Color(0xFFFFFFFF),
        secondary = Color(0xFFCB8E6B), accent = Color(0xFFE8C9A0),
        background = Color(0xFFFDF4F3), surface = Color(0xFFFFFFFF),
        surfaceVariant = Color(0xFFF7E7E7), onSurface = Color(0xFF2C1E20),
        onSurfaceVariant = Color(0xFF7A5C60), outline = Color(0xFFE6C9CC),
        gradient = listOf(Color(0xFFFDF4F3), Color(0xFFF3DDDD)),
    )

    val PearlIvory = ThemeSpec(
        id = "pearl_ivory", displayName = "Pearl Ivory", isDark = false,
        primary = Color(0xFFB08D57), onPrimary = Color(0xFFFFFFFF),
        secondary = Color(0xFFCBB994), accent = Color(0xFFDAC7A0),
        background = Color(0xFFFBF8F1), surface = Color(0xFFFFFFFF),
        surfaceVariant = Color(0xFFF1EBDD), onSurface = Color(0xFF2A251B),
        onSurfaceVariant = Color(0xFF766B54), outline = Color(0xFFE1D8C4),
        gradient = listOf(Color(0xFFFBF8F1), Color(0xFFEDE3CE)),
    )

    /** Master list — Settings iterates this. */
    val all: List<ThemeSpec> = listOf(
        RoyalObsidian, MidnightSapphire, EmeraldEmpire, CrimsonVelvet, AmethystLuxe,
        OnyxCopper, TrafficRoyale, PlatinumFrost, RoseQuartz, PearlIvory,
    )

    val default: ThemeSpec = RoyalObsidian

    fun byId(id: String?): ThemeSpec = all.firstOrNull { it.id == id } ?: default
}
