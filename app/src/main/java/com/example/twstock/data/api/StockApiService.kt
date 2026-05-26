package com.example.twstock.data.api

import com.example.twstock.data.model.BwiBbuDto
import com.example.twstock.data.model.StockDayAvgDto
import com.example.twstock.data.model.StockDayDto
import retrofit2.http.GET

interface StockApiService {

    @GET("exchangeReport/BWIBBU_ALL")
    suspend fun getBwiBbu(): List<BwiBbuDto>

    @GET("exchangeReport/STOCK_DAY_AVG_ALL")
    suspend fun getStockDayAvg(): List<StockDayAvgDto>

    @GET("exchangeReport/STOCK_DAY_ALL")
    suspend fun getStockDay(): List<StockDayDto>
}
