package com.example.twstock.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = false)
data class BwiBbuDto(
    @Json(name = "Code") val code: String?,
    @Json(name = "Name") val name: String?,
    @Json(name = "PEratio") val peRatio: String?,
    @Json(name = "DividendYield") val dividendYield: String?,
    @Json(name = "PBratio") val pbRatio: String?,
)
