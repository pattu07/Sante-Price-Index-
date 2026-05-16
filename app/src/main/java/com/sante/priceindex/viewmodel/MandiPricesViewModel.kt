package com.sante.priceindex.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sante.priceindex.models.MandiPrice
import com.sante.priceindex.repository.MandiRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MandiPricesUiState(
    val prices: List<MandiPrice> = emptyList(),
    val query: String = "",
    val isRefreshing: Boolean = false,
    val message: String? = null
)

@HiltViewModel
class MandiPricesViewModel @Inject constructor(
    private val repository: MandiRepository
) : ViewModel() {
    private val query = MutableStateFlow("")
    private val refreshing = MutableStateFlow(false)
    private val message = MutableStateFlow<String?>(null)

    val uiState: StateFlow<MandiPricesUiState> = combine(
        repository.cachedPrices,
        query,
        refreshing,
        message
    ) { prices, queryText, loading, msg ->
        val filtered = prices.filter { it.productName.contains(queryText, ignoreCase = true) }
        MandiPricesUiState(filtered, queryText, loading, msg)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MandiPricesUiState())

    init {
        refresh()
    }

    fun onQueryChange(value: String) {
        query.value = value
    }

    fun refresh() {
        viewModelScope.launch {
            refreshing.value = true
            val result = repository.refreshPrices()
            message.value = result.exceptionOrNull()?.let { "Offline mode: showing saved prices" }
            refreshing.value = false
        }
    }
}
