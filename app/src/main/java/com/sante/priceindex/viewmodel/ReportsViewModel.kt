package com.sante.priceindex.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sante.priceindex.repository.ReportRepository
import com.sante.priceindex.room.CalculationReportEntity
import com.sante.priceindex.utils.PdfExportUtil
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor(
    private val repository: ReportRepository
) : ViewModel() {
    val reports: StateFlow<List<CalculationReportEntity>> = repository.reportRows
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun delete(report: CalculationReportEntity) {
        viewModelScope.launch { repository.delete(report) }
    }

    fun export(context: Context, report: CalculationReportEntity): Uri =
        PdfExportUtil.exportCalculation(context, report.toResult())
}
