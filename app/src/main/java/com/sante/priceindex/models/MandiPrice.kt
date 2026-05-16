package com.sante.priceindex.models

data class MandiPrice(
    val id: String = "",
    val productName: String = "",
    val price: Double = 0.0,
    val trend: PriceTrend = PriceTrend.STABLE,
    val updatedAt: String = "",
    val isCached: Boolean = false
)

enum class PriceTrend {
    UP, DOWN, STABLE
}
