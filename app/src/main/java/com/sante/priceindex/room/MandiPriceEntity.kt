package com.sante.priceindex.room

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.sante.priceindex.models.MandiPrice
import com.sante.priceindex.models.PriceTrend

@Entity(tableName = "mandi_prices")
data class MandiPriceEntity(
    @PrimaryKey val id: String,
    val productName: String,
    val price: Double,
    val trend: String,
    val updatedAt: String,
    val cachedAt: Long = System.currentTimeMillis()
) {
    fun toModel() = MandiPrice(
        id = id,
        productName = productName,
        price = price,
        trend = runCatching { PriceTrend.valueOf(trend) }.getOrDefault(PriceTrend.STABLE),
        updatedAt = updatedAt,
        isCached = true
    )
}

fun MandiPrice.toEntity() = MandiPriceEntity(
    id = id,
    productName = productName,
    price = price,
    trend = trend.name,
    updatedAt = updatedAt
)
