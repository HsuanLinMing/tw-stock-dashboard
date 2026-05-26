package com.example.twstock.domain.model

data class StockDisplayItem(
    val code: String,
    val name: String,
    val openingPrice: Double?,
    val highestPrice: Double?,
    val lowestPrice: Double?,
    val closingPrice: Double?,
    val monthlyAveragePrice: Double?,
    val change: Double?,
    val transaction: Long?,
    val tradeVolume: Long?,
    val tradeValue: Long?,
    val peRatio: Double?,
    val dividendYield: Double?,
    val pbRatio: Double?,
) {
    val trendVsMonthly: Trend
        get() = when {
            closingPrice == null || monthlyAveragePrice == null -> Trend.UNKNOWN
            closingPrice > monthlyAveragePrice -> Trend.ABOVE
            closingPrice < monthlyAveragePrice -> Trend.BELOW
            else -> Trend.EQUAL
        }

    enum class Trend { ABOVE, BELOW, EQUAL, UNKNOWN }
}
