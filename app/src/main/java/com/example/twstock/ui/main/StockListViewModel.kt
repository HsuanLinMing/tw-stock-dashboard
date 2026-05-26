package com.example.twstock.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.twstock.data.api.ApiClient
import com.example.twstock.data.repository.StockRepository
import com.example.twstock.data.repository.StockRepositoryImpl
import com.example.twstock.domain.model.SortOption
import com.example.twstock.domain.model.StockDisplayItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException

class StockListViewModel(
    private val repository: StockRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(StockListUiState(isLoading = true))
    val state: StateFlow<StockListUiState> = _state.asStateFlow()

    init {
        load(initial = true)
    }

    fun refresh() = load(initial = false)

    fun setSort(option: SortOption) {
        if (option == _state.value.sort) return
        _state.update { current ->
            current.copy(
                sort = option,
                items = applySort(current.items, option),
            )
        }
    }

    private fun load(initial: Boolean) {
        _state.update {
            it.copy(
                isLoading = initial && it.items.isEmpty(),
                isRefreshing = !initial || it.items.isNotEmpty(),
                errorMessage = null,
            )
        }
        viewModelScope.launch {
            runCatching { repository.loadStocks() }
                .onSuccess { items ->
                    _state.update { current ->
                        current.copy(
                            items = applySort(items, current.sort),
                            isLoading = false,
                            isRefreshing = false,
                            errorMessage = null,
                        )
                    }
                }
                .onFailure { e ->
                    _state.update { current ->
                        current.copy(
                            isLoading = false,
                            isRefreshing = false,
                            errorMessage = mapError(e),
                        )
                    }
                }
        }
    }

    private fun applySort(items: List<StockDisplayItem>, option: SortOption): List<StockDisplayItem> =
        when (option) {
            SortOption.CODE_DESC -> items.sortedByDescending { it.code }
            SortOption.CODE_ASC -> items.sortedBy { it.code }
        }

    private fun mapError(e: Throwable): String = when (e) {
        is IOException -> "網路連線異常，請稍後再試"
        else -> e.message ?: "資料載入失敗"
    }

    class Factory(
        private val repository: StockRepository = StockRepositoryImpl(ApiClient.stockApi),
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            StockListViewModel(repository) as T
    }
}
