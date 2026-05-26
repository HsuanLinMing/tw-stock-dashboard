package com.example.twstock.ui.main

import com.example.twstock.domain.model.SortOption
import com.example.twstock.domain.model.StockDisplayItem

data class StockListUiState(
    val items: List<StockDisplayItem> = emptyList(),
    val sort: SortOption = SortOption.CODE_DESC,
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val errorMessage: String? = null,
) {
    val hasData: Boolean get() = items.isNotEmpty()
    val showFullError: Boolean get() = errorMessage != null && items.isEmpty()
}
