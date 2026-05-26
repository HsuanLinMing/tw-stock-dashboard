package com.example.twstock.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = false)
data class StockDayAvgDto(
    @Json(name = "Code") val code: String?,
    @Json(name = "Name") val name: String?,
    @Json(name = "ClosingPrice") val closingPrice: String?,
    @Json(name = "MonthlyAveragePrice") val monthlyAveragePrice: String?,
)
