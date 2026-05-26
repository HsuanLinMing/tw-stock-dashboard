package com.example.twstock.util

// TWSE numeric fields arrive as strings with commas, "--", blanks, etc.
// All parsing funnels through here so the rest of the app handles Double/Long.
object NumberParser {

    private val invalidTokens = setOf("", "--", "-", "N/A", "null")

    fun toDouble(raw: String?): Double? = clean(raw)?.toDoubleOrNull()

    fun toLong(raw: String?): Long? {
        val cleaned = clean(raw) ?: return null
        return cleaned.toLongOrNull() ?: cleaned.toDoubleOrNull()?.toLong()
    }

    private fun clean(raw: String?): String? {
        if (raw == null) return null
        val trimmed = raw.trim()
        if (trimmed in invalidTokens) return null
        val normalized = trimmed.replace(",", "").replace("　", "")
        if (normalized.isEmpty() || normalized in invalidTokens) return null
        return normalized
    }
}
