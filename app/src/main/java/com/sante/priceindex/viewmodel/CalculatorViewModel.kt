package com.sante.priceindex.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sante.priceindex.models.CalculationInput
import com.sante.priceindex.models.CalculationResult
import com.sante.priceindex.repository.ReportRepository
import com.sante.priceindex.utils.PdfExportUtil
import com.sante.priceindex.utils.PriceCalculator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CalculatorUiState(
    val input: CalculationInput = CalculationInput(),
    val result: CalculationResult? = null,
    val error: String? = null,
    val message: String? = null
)

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val reportRepository: ReportRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(CalculatorUiState())
    val uiState: StateFlow<CalculatorUiState> = _uiState.asStateFlow()

    fun updateInput(input: CalculationInput) {
        _uiState.value = _uiState.value.copy(input = input, error = null, message = null)
    }

    fun calculate() {
        PriceCalculator.calculate(_uiState.value.input)
            .onSuccess { _uiState.value = _uiState.value.copy(result = it, error = null) }
            .onFailure { _uiState.value = _uiState.value.copy(error = it.message ?: "Invalid input") }
    }

    fun reset() {
        _uiState.value = CalculatorUiState()
    }

    fun saveCalculation() {
        val result = _uiState.value.result ?: run {
            _uiState.value = _uiState.value.copy(error = "Calculate before saving")
            return
        }
        viewModelScope.launch {
            reportRepository.save(result)
            _uiState.value = _uiState.value.copy(message = "Calculation saved")
        }
    }

    fun exportPdf(context: Context): Uri? {
        val result = _uiState.value.result ?: run {
            _uiState.value = _uiState.value.copy(error = "Calculate before exporting")
            return null
        }
        return PdfExportUtil.exportCalculation(context, result)
    }
}
