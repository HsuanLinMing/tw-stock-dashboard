package com.example.twstock.data.repository

import com.example.twstock.data.api.StockApiService
import com.example.twstock.domain.mapper.StockMapper
import com.example.twstock.domain.model.StockDisplayItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext

class StockRepositoryImpl(
    private val api: StockApiService,
    private val mapper: StockMapper = StockMapper(),
) : StockRepository {

    // Fetch the three reports in parallel and merge on IO. Any failure cancels the rest.
    override suspend fun loadStocks(): List<StockDisplayItem> = withContext(Dispatchers.IO) {
        coroutineScope {
            val bwi = async { api.getBwiBbu() }
            val avg = async { api.getStockDayAvg() }
            val day = async { api.getStockDay() }
            mapper.merge(
                day = day.await(),
                avg = avg.await(),
                bwi = bwi.await(),
            )
        }
    }
}
