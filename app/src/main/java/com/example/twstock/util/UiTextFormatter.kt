package com.example.twstock.util

import java.text.DecimalFormat

object UiTextFormatter {

    private val priceFormat = DecimalFormat("#,##0.00")
    private val intFormat = DecimalFormat("#,##0")
    private val percentFormat = DecimalFormat("#,##0.00")

    private const val EMPTY = "--"

    fun price(value: Double?): String = value?.let { priceFormat.format(it) } ?: EMPTY

    fun signedPrice(value: Double?): String {
        if (value == null) return EMPTY
        val sign = if (value > 0) "+" else ""
        return sign + priceFormat.format(value)
    }

    fun count(value: Long?): String = value?.let { intFormat.format(it) } ?: EMPTY

    fun percent(value: Double?): String = value?.let { percentFormat.format(it) + "%" } ?: EMPTY

    fun ratio(value: Double?): String = value?.let { priceFormat.format(it) } ?: EMPTY
}
