package com.example.twstock.domain.mapper

import com.example.twstock.data.model.BwiBbuDto
import com.example.twstock.data.model.StockDayAvgDto
import com.example.twstock.data.model.StockDayDto
import com.example.twstock.domain.model.StockDisplayItem
import com.example.twstock.util.NumberParser

// Joins the three TWSE reports by stock Code into a single UI model.
// STOCK_DAY_ALL drives the row list; missing entries in AVG / BWIBBU just leave
// optional fields null so the card / dialog can show "--" instead of crashing.
class StockMapper {

    fun merge(
        day: List<StockDayDto>,
        avg: List<StockDayAvgDto>,
        bwi: List<BwiBbuDto>,
    ): List<StockDisplayItem> {
        val avgByCode = avg.associateBy { it.code.orEmpty() }
        val bwiByCode = bwi.associateBy { it.code.orEmpty() }

        return day.mapNotNull { d ->
            val code = d.code?.takeIf { it.isNotBlank() } ?: return@mapNotNull null
            val name = d.name?.takeIf { it.isNotBlank() } ?: return@mapNotNull null
            val a = avgByCode[code]
            val b = bwiByCode[code]

            StockDisplayItem(
                code = code,
                name = name,
                openingPrice = NumberParser.toDouble(d.openingPrice),
                highestPrice = NumberParser.toDouble(d.highestPrice),
                lowestPrice = NumberParser.toDouble(d.lowestPrice),
                closingPrice = NumberParser.toDouble(d.closingPrice)
                    ?: NumberParser.toDouble(a?.closingPrice),
                monthlyAveragePrice = NumberParser.toDouble(a?.monthlyAveragePrice),
                change = NumberParser.toDouble(d.change),
                transaction = NumberParser.toLong(d.transaction),
                tradeVolume = NumberParser.toLong(d.tradeVolume),
                tradeValue = NumberParser.toLong(d.tradeValue),
                peRatio = NumberParser.toDouble(b?.peRatio),
                dividendYield = NumberParser.toDouble(b?.dividendYield),
                pbRatio = NumberParser.toDouble(b?.pbRatio),
            )
        }
    }
}
