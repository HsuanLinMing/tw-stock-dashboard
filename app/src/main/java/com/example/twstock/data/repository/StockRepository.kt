package com.example.twstock.data.repository

import com.example.twstock.domain.model.StockDisplayItem

interface StockRepository {
    suspend fun loadStocks(): List<StockDisplayItem>
}
