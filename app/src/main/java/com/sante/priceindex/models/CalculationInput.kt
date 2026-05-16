package com.sante.priceindex.models

data class CalculationInput(
    val productName: String = "",
    val wholesalePrice: String = "",
    val transportCost: String = "",
    val wastePercentage: String = "",
    val desiredProfitPercentage: String = "",
    val quantityPurchased: String = ""
)
