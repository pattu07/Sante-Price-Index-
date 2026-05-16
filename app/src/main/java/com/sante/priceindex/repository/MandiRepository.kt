package com.sante.priceindex.repository

import com.sante.priceindex.firebase.FirebaseMandiService
import com.sante.priceindex.models.MandiPrice
import com.sante.priceindex.models.PriceTrend
import com.sante.priceindex.room.MandiPriceDao
import com.sante.priceindex.room.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MandiRepository @Inject constructor(
    private val firebaseService: FirebaseMandiService,
    private val mandiPriceDao: MandiPriceDao
) {
    val cachedPrices: Flow<List<MandiPrice>> =
        mandiPriceDao.observePrices().map { rows -> rows.map { it.toModel() } }

    suspend fun refreshPrices(): Result<List<MandiPrice>> {
        val remote = firebaseService.fetchMandiPrices()
        val prices = remote.getOrNull().orEmpty().ifEmpty { samplePrices() }
        if (prices.isNotEmpty()) mandiPriceDao.upsertAll(prices.map { it.toEntity() })
        return if (remote.isSuccess) Result.success(prices) else Result.failure(remote.exceptionOrNull()!!)
    }

    private fun samplePrices() = listOf(
        MandiPrice("onion", "Onion", 28.0, PriceTrend.UP, "10:30 AM"),
        MandiPrice("tomato", "Tomato", 35.0, PriceTrend.UP, "10:30 AM"),
        MandiPrice("potato", "Potato", 22.0, PriceTrend.DOWN, "10:30 AM"),
        MandiPrice("chilli", "Chilli", 60.0, PriceTrend.STABLE, "10:30 AM"),
        MandiPrice("garlic", "Garlic", 90.0, PriceTrend.UP, "10:30 AM"),
        MandiPrice("banana", "Banana", 32.0, PriceTrend.DOWN, "10:30 AM")
    )
}
