package com.sante.priceindex.utils

import com.sante.priceindex.models.CalculationInput
import com.sante.priceindex.models.CalculationResult

object PriceCalculator {
    fun calculate(input: CalculationInput): Result<CalculationResult> = runCatching {
        val productName = input.productName.trim()
        val wholesalePrice = input.wholesalePrice.toDoubleOrNull()
        val transportCost = input.transportCost.toDoubleOrNull()
        val wastePercentage = input.wastePercentage.toDoubleOrNull()
        val desiredProfitPercentage = input.desiredProfitPercentage.toDoubleOrNull()
        val quantity = input.quantityPurchased.toDoubleOrNull()

        require(productName.isNotBlank()) { "Enter product name" }
        requireNotNull(wholesalePrice) { "Enter wholesale price" }
        requireNotNull(transportCost) { "Enter transport cost" }
        requireNotNull(wastePercentage) { "Enter waste percentage" }
        requireNotNull(desiredProfitPercentage) { "Enter profit percentage" }
        requireNotNull(quantity) { "Enter quantity purchased" }
        require(listOf(wholesalePrice, transportCost, wastePercentage, desiredProfitPercentage, quantity).all { it >= 0.0 }) {
            "Negative values are not allowed"
        }

        val effectiveCost = wholesalePrice + transportCost + (wastePercentage / 100.0 * wholesalePrice)
        val rrp = effectiveCost + (desiredProfitPercentage / 100.0 * effectiveCost)
        val expectedProfit = (rrp - effectiveCost) * quantity
        val grossSales = rrp * quantity
        val totalCost = effectiveCost * quantity
        val netProfit = grossSales - totalCost

        CalculationResult(
            productName = productName,
            effectiveCost = effectiveCost,
            recommendedRetailPrice = rrp,
            expectedProfit = expectedProfit,
            grossSales = grossSales,
            netProfit = netProfit,
            totalCost = totalCost,
            quantity = quantity
        )
    }
}
