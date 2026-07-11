package com.luxe.dialer.domain.model

data class Contact(
    val id: Long,
    val displayName: String,
    val phoneNumber: String,
    val photoUri: String? = null,
    val isFavorite: Boolean = false,
) {
    val initials: String
        get() = displayName.trim().split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
            .ifBlank { "#" }
}
