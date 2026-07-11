package com.luxe.dialer.core.util

/** Lightweight number normalization/formatting (no libphonenumber dependency). */
object PhoneNumberUtil {

    /** Strips formatting for stable keys/comparison. Keeps a leading '+'. */
    fun normalize(raw: String): String {
        val trimmed = raw.trim()
        val hasPlus = trimmed.startsWith("+")
        val digits = trimmed.filter { it.isDigit() }
        return if (hasPlus) "+$digits" else digits
    }

    /** Pretty grouping for display, e.g. +91 98300 12345 / 234 567 8900. */
    fun format(raw: String): String {
        val n = normalize(raw)
        if (n.length < 7) return raw
        return when {
            n.startsWith("+91") && n.length == 13 ->
                "+91 ${n.substring(3, 8)} ${n.substring(8)}"
            n.length == 10 ->
                "${n.substring(0, 3)} ${n.substring(3, 6)} ${n.substring(6)}"
            n.startsWith("+1") && n.length == 12 ->
                "+1 ${n.substring(2, 5)} ${n.substring(5, 8)} ${n.substring(8)}"
            else -> n
        }
    }
}
