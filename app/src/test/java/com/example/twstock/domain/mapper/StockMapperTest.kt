package com.example.twstock.domain.mapper

import com.example.twstock.data.model.BwiBbuDto
import com.example.twstock.data.model.StockDayAvgDto
import com.example.twstock.data.model.StockDayDto
import com.example.twstock.domain.model.StockDisplayItem.Trend
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class StockMapperTest {

    private val mapper = StockMapper()

    @Test
    fun `merges three sources by code`() {
        val day = listOf(
            StockDayDto(
                code = "2330", name = "台積電",
                tradeVolume = "1,000", tradeValue = "500,000",
                openingPrice = "500", highestPrice = "510", lowestPrice = "495",
                closingPrice = "505", change = "+5", transaction = "200",
            ),
        )
        val avg = listOf(
            StockDayAvgDto(code = "2330", name = "台積電", closingPrice = "505", monthlyAveragePrice = "498"),
        )
        val bwi = listOf(
            BwiBbuDto(code = "2330", name = "台積電", peRatio = "20.5", dividendYield = "2.5", pbRatio = "5.1"),
        )

        val result = mapper.merge(day, avg, bwi)
        assertEquals(1, result.size)
        val item = result[0]
        assertEquals("2330", item.code)
        assertEquals(505.0, item.closingPrice)
        assertEquals(498.0, item.monthlyAveragePrice)
        assertEquals(20.5, item.peRatio)
        assertEquals(2.5, item.dividendYield)
        assertEquals(5.1, item.pbRatio)
        assertEquals(1000L, item.tradeVolume)
    }

    @Test
    fun `still produces item when BWIBBU missing`() {
        val day = listOf(
            StockDayDto(
                code = "0050", name = "元大台灣50",
                tradeVolume = "100", tradeValue = "1000",
                openingPrice = "100", highestPrice = "101", lowestPrice = "99",
                closingPrice = "100", change = "0", transaction = "10",
            ),
        )
        val avg = listOf(
            StockDayAvgDto(code = "0050", name = "元大台灣50", closingPrice = "100", monthlyAveragePrice = "98"),
        )
        val result = mapper.merge(day, avg, bwi = emptyList())
        assertEquals(1, result.size)
        assertNull(result[0].peRatio)
        assertNull(result[0].dividendYield)
        assertNull(result[0].pbRatio)
    }

    @Test
    fun `trend ABOVE when closing greater than monthly avg`() {
        val item = mapper.merge(
            day = listOf(StockDayDto("1", "A", null, null, null, null, null, "120", null, null)),
            avg = listOf(StockDayAvgDto("1", "A", "120", "100")),
            bwi = emptyList(),
        ).single()
        assertEquals(Trend.ABOVE, item.trendVsMonthly)
    }

    @Test
    fun `trend BELOW when closing less than monthly avg`() {
        val item = mapper.merge(
            day = listOf(StockDayDto("1", "A", null, null, null, null, null, "80", null, null)),
            avg = listOf(StockDayAvgDto("1", "A", "80", "100")),
            bwi = emptyList(),
        ).single()
        assertEquals(Trend.BELOW, item.trendVsMonthly)
    }

    @Test
    fun `trend UNKNOWN when monthly avg missing`() {
        val item = mapper.merge(
            day = listOf(StockDayDto("1", "A", null, null, null, null, null, "100", null, null)),
            avg = emptyList(),
            bwi = emptyList(),
        ).single()
        assertEquals(Trend.UNKNOWN, item.trendVsMonthly)
    }

    @Test
    fun `change parses sign correctly`() {
        val items = mapper.merge(
            day = listOf(
                StockDayDto("1", "A", null, null, null, null, null, null, "+1.5", null),
                StockDayDto("2", "B", null, null, null, null, null, null, "-0.5", null),
                StockDayDto("3", "C", null, null, null, null, null, null, "--", null),
            ),
            avg = emptyList(),
            bwi = emptyList(),
        )
        assertEquals(1.5, items[0].change)
        assertEquals(-0.5, items[1].change)
        assertNull(items[2].change)
    }

    @Test
    fun `rows without code or name are dropped`() {
        val items = mapper.merge(
            day = listOf(
                StockDayDto(null, "name", null, null, null, null, null, null, null, null),
                StockDayDto("1", null, null, null, null, null, null, null, null, null),
                StockDayDto("2", "ok", null, null, null, null, null, null, null, null),
            ),
            avg = emptyList(),
            bwi = emptyList(),
        )
        assertEquals(1, items.size)
        assertEquals("2", items[0].code)
    }
}
