package com.luxe.dialer.domain.model

enum class CallType { INCOMING, OUTGOING, MISSED, REJECTED, BLOCKED, VOICEMAIL, UNKNOWN }

data class CallLogEntry(
    val id: Long,
    val number: String,
    val cachedName: String?,
    val type: CallType,
    val timestampMillis: Long,
    val durationSeconds: Long,
    val photoUri: String? = null,
) {
    val label: String get() = cachedName?.takeIf { it.isNotBlank() } ?: number
}
