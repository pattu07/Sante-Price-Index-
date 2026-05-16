package com.sante.priceindex.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CalculationReportDao {
    @Query("SELECT * FROM calculation_reports ORDER BY savedAt DESC")
    fun observeReports(): Flow<List<CalculationReportEntity>>

    @Insert
    suspend fun insert(report: CalculationReportEntity): Long

    @Delete
    suspend fun delete(report: CalculationReportEntity)
}
