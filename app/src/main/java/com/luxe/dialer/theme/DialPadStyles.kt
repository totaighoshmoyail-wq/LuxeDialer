package com.luxe.dialer.theme

/** Shape of a dial-pad key. */
enum class KeyShape { CIRCLE, ROUNDED_SQUARE, SQUIRCLE, HEXAGON, DIAMOND, PILL }

/** How a key is filled / decorated. */
enum class KeyFill { SOLID, OUTLINE, GLASS, GRADIENT, GLOW, ELEVATED, GOLD_RING }

/**
 * A dial-pad style expressed as parameters. All 10 styles render through the SAME
 * composable ([com.luxe.dialer.ui.dialer.DialPad]) driven by these values, so every
 * style is real and visually distinct — no dead/stub screens.
 */
data class DialPadStyle(
    val id: String,
    val displayName: String,
    val shape: KeyShape,
    val fill: KeyFill,
    val showLetters: Boolean,      // ABC/DEF sub-labels
    val keySizeDp: Int,
    val gapDp: Int,
    val cornerPercent: Int,        // for ROUNDED_SQUARE / SQUIRCLE
    val pressScale: Float,         // tap feedback
    val useAccentDigits: Boolean,  // digit color uses theme accent vs onSurface
)

object DialPadStyles {
    val ClassicCircles = DialPadStyle("classic", "Classic Circles", KeyShape.CIRCLE, KeyFill.SOLID, true, 74, 16, 50, 0.92f, false)
    val GlassMorphism = DialPadStyle("glass", "Glass Morphism", KeyShape.CIRCLE, KeyFill.GLASS, true, 76, 18, 50, 0.94f, true)
    val NeonGlow = DialPadStyle("neon", "Neon Glow", KeyShape.CIRCLE, KeyFill.GLOW, false, 72, 20, 50, 0.90f, true)
    val MinimalOutline = DialPadStyle("minimal", "Minimal Outline", KeyShape.CIRCLE, KeyFill.OUTLINE, false, 70, 22, 50, 0.95f, false)
    val SquircleSolid = DialPadStyle("squircle", "Squircle Solid", KeyShape.SQUIRCLE, KeyFill.SOLID, true, 74, 14, 40, 0.92f, false)
    val GradientOrbs = DialPadStyle("gradient", "Gradient Orbs", KeyShape.CIRCLE, KeyFill.GRADIENT, false, 78, 16, 50, 0.90f, true)
    val HexagonGrid = DialPadStyle("hexagon", "Hexagon Grid", KeyShape.HEXAGON, KeyFill.SOLID, false, 76, 12, 0, 0.93f, false)
    val FlatSquare = DialPadStyle("flat", "Flat Square", KeyShape.ROUNDED_SQUARE, KeyFill.SOLID, true, 72, 12, 22, 0.96f, false)
    val ElevatedCards = DialPadStyle("elevated", "Elevated Cards", KeyShape.ROUNDED_SQUARE, KeyFill.ELEVATED, true, 74, 14, 28, 0.94f, false)
    val LuxeGoldRing = DialPadStyle("gold_ring", "Luxe Gold Ring", KeyShape.CIRCLE, KeyFill.GOLD_RING, true, 76, 16, 50, 0.92f, true)

    val all = listOf(
        ClassicCircles, GlassMorphism, NeonGlow, MinimalOutline, SquircleSolid,
        GradientOrbs, HexagonGrid, FlatSquare, ElevatedCards, LuxeGoldRing,
    )
    val default = ClassicCircles
    fun byId(id: String?) = all.firstOrNull { it.id == id } ?: default
}
