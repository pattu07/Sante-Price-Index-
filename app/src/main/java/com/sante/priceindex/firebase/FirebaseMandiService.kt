package com.sante.priceindex.firebase

import android.content.Context
import com.google.firebase.FirebaseApp
import com.google.firebase.database.FirebaseDatabase
import com.sante.priceindex.models.MandiPrice
import com.sante.priceindex.models.PriceTrend
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import dagger.hilt.android.qualifiers.ApplicationContext

class FirebaseMandiService @Inject constructor(
    @ApplicationContext private val context: Context
) {
    suspend fun fetchMandiPrices(): Result<List<MandiPrice>> = runCatching {
        if (FirebaseApp.getApps(context).isEmpty()) {
            return@runCatching emptyList()
        }
        val snapshot = FirebaseDatabase.getInstance()
            .reference
            .child("mandi_prices")
            .get()
            .await()

        snapshot.children.mapNotNull { child ->
            val id = child.key ?: return@mapNotNull null
            val price = child.child("price").getValue(Double::class.java)
                ?: child.child("price").getValue(Long::class.java)?.toDouble()
                ?: return@mapNotNull null
            val trendRaw = child.child("trend").getValue(String::class.java).orEmpty()
            MandiPrice(
                id = id,
                productName = id.replaceFirstChar { it.uppercase() },
                price = price,
                trend = when (trendRaw.lowercase()) {
                    "up" -> PriceTrend.UP
                    "down" -> PriceTrend.DOWN
                    else -> PriceTrend.STABLE
                },
                updatedAt = child.child("updatedAt").getValue(String::class.java).orEmpty()
            )
        }
    }.recoverCatching {
        throw it
    }
}
