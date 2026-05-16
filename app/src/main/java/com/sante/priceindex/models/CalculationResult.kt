package com.sante.priceindex.models

data class CalculationResult(
    val productName: String,
    val effectiveCost: Double,
    val recommendedRetailPrice: Double,
    val expectedProfit: Double,
    val grossSales: Double,
    val netProfit: Double,
    val totalCost: Double,
    val quantity: Double,
    val savedAt: Long = System.currentTimeMillis()
)
