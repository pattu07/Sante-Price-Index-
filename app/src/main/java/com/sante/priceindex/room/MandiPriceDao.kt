package com.sante.priceindex.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MandiPriceDao {
    @Query("SELECT * FROM mandi_prices ORDER BY productName")
    fun observePrices(): Flow<List<MandiPriceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(prices: List<MandiPriceEntity>)
}
