package com.sante.priceindex.room

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.sante.priceindex.models.CalculationResult

@Entity(tableName = "calculation_reports")
data class CalculationReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val productName: String,
    val effectiveCost: Double,
    val recommendedRetailPrice: Double,
    val expectedProfit: Double,
    val grossSales: Double,
    val netProfit: Double,
    val totalCost: Double,
    val quantity: Double,
    val savedAt: Long
) {
    fun toResult() = CalculationResult(
        productName = productName,
        effectiveCost = effectiveCost,
        recommendedRetailPrice = recommendedRetailPrice,
        expectedProfit = expectedProfit,
        grossSales = grossSales,
        netProfit = netProfit,
        totalCost = totalCost,
        quantity = quantity,
        savedAt = savedAt
    )
}

fun CalculationResult.toEntity() = CalculationReportEntity(
    productName = productName,
    effectiveCost = effectiveCost,
    recommendedRetailPrice = recommendedRetailPrice,
    expectedProfit = expectedProfit,
    grossSales = grossSales,
    netProfit = netProfit,
    totalCost = totalCost,
    quantity = quantity,
    savedAt = savedAt
)
