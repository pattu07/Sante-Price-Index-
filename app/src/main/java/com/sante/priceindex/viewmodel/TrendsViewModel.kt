package com.sante.priceindex.viewmodel

import androidx.lifecycle.ViewModel
import com.sante.priceindex.models.TrendPoint
import com.sante.priceindex.utils.AiRecommendationEngine
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import kotlin.math.abs

data class TrendsUiState(
    val products: List<String> = listOf("Onion", "Tomato", "Potato", "Chilli", "Garlic", "Banana"),
    val selectedProduct: String = "Tomato",
    val points: List<TrendPoint> = emptyList(),
    val recommendation: String = ""
)

@HiltViewModel
class TrendsViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(TrendsUiState())
    val uiState: StateFlow<TrendsUiState> = _uiState.asStateFlow()

    init {
        selectProduct("Tomato")
    }

    fun selectProduct(product: String) {
        val seed = abs(product.hashCode() % 18) + 20
        val labels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
        val points = labels.mapIndexed { index, label ->
            val price = seed + ((index * 3 + product.length) % 11) - if (index == 5) 4 else 0
            TrendPoint(label, price.toDouble())
        }
        _uiState.value = TrendsUiState(
            selectedProduct = product,
            points = points,
            recommendation = AiRecommendationEngine.recommendation(product, points)
        )
    }
}
