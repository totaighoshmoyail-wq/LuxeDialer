package com.luxe.dialer.domain.model

/** All user-selectable presentation state, persisted via DataStore. */
data class AppSettings(
    val themeId: String,
    val dialPadStyleId: String,
    val callScreenStyleId: String,
    val hapticsEnabled: Boolean = true,
    val dialToneEnabled: Boolean = true,
)
