package com.sante.priceindex.room

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [MandiPriceEntity::class, CalculationReportEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SanteDatabase : RoomDatabase() {
    abstract fun mandiPriceDao(): MandiPriceDao
    abstract fun calculationReportDao(): CalculationReportDao
}
