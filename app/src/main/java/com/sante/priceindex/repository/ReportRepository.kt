package com.sante.priceindex.repository

import com.sante.priceindex.models.CalculationResult
import com.sante.priceindex.room.CalculationReportDao
import com.sante.priceindex.room.CalculationReportEntity
import com.sante.priceindex.room.toEntity
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReportRepository @Inject constructor(
    private val reportDao: CalculationReportDao
) {
    val reports = reportDao.observeReports().map { rows -> rows.map { it.toResult() } }
    val reportRows = reportDao.observeReports()

    suspend fun save(result: CalculationResult) = reportDao.insert(result.toEntity())
    suspend fun delete(row: CalculationReportEntity) = reportDao.delete(row)
}
