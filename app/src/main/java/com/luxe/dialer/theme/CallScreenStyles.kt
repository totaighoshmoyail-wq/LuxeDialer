package com.luxe.dialer.theme

/** Where the answer/decline controls sit. */
enum class ControlLayout { CLASSIC_BOTTOM, SWIPE_ARC, FLOATING_PILL, SPLIT_SIDES }
/** How the caller avatar is presented. */
enum class AvatarStyle { CIRCLE, RING, FULL_BLEED, BLURRED_HERO }
/** Background treatment behind the caller. */
enum class CallBackground { THEME_GRADIENT, SOLID, BLURRED_PHOTO, RADIAL_GLOW }

/**
 * A call-screen style expressed as parameters. Rendered by
 * [com.luxe.dialer.ui.callscreen.CallScreen] for both the live in-call UI
 * (when set as default dialer) and the in-app preview.
 */
data class CallScreenStyle(
    val id: String,
    val displayName: String,
    val avatar: AvatarStyle,
    val controls: ControlLayout,
    val background: CallBackground,
    val roundButtons: Boolean,
    val showBlurScrim: Boolean,
    val accentControls: Boolean,
)

object CallScreenStyles {
    val RoyalGradient = CallScreenStyle("royal", "Royal Gradient", AvatarStyle.RING, ControlLayout.CLASSIC_BOTTOM, CallBackground.THEME_GRADIENT, true, false, true)
    val FullBleedHero = CallScreenStyle("hero", "Full-Bleed Hero", AvatarStyle.FULL_BLEED, ControlLayout.FLOATING_PILL, CallBackground.BLURRED_PHOTO, true, true, false)
    val MinimalMono = CallScreenStyle("minimal", "Minimal Mono", AvatarStyle.CIRCLE, ControlLayout.CLASSIC_BOTTOM, CallBackground.SOLID, false, false, false)
    val GlassPanel = CallScreenStyle("glass", "Glass Panel", AvatarStyle.CIRCLE, ControlLayout.FLOATING_PILL, CallBackground.RADIAL_GLOW, true, true, true)
    val SwipeToAnswer = CallScreenStyle("swipe", "Swipe To Answer", AvatarStyle.RING, ControlLayout.SWIPE_ARC, CallBackground.THEME_GRADIENT, true, false, true)
    val SplitControls = CallScreenStyle("split", "Split Controls", AvatarStyle.CIRCLE, ControlLayout.SPLIT_SIDES, CallBackground.SOLID, true, false, false)
    val RadialAura = CallScreenStyle("aura", "Radial Aura", AvatarStyle.BLURRED_HERO, ControlLayout.CLASSIC_BOTTOM, CallBackground.RADIAL_GLOW, true, true, true)
    val NeonPulse = CallScreenStyle("neon", "Neon Pulse", AvatarStyle.RING, ControlLayout.FLOATING_PILL, CallBackground.SOLID, true, false, true)
    val PortraitCard = CallScreenStyle("portrait", "Portrait Card", AvatarStyle.FULL_BLEED, ControlLayout.CLASSIC_BOTTOM, CallBackground.BLURRED_PHOTO, true, true, false)
    val LuxeSpotlight = CallScreenStyle("spotlight", "Luxe Spotlight", AvatarStyle.RING, ControlLayout.SPLIT_SIDES, CallBackground.RADIAL_GLOW, true, true, true)

    val all = listOf(
        RoyalGradient, FullBleedHero, MinimalMono, GlassPanel, SwipeToAnswer,
        SplitControls, RadialAura, NeonPulse, PortraitCard, LuxeSpotlight,
    )
    val default = RoyalGradient
    fun byId(id: String?) = all.firstOrNull { it.id == id } ?: default
}
