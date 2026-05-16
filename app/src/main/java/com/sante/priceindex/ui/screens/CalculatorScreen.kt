package com.sante.priceindex.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sante.priceindex.models.CalculationInput
import com.sante.priceindex.models.CalculationResult
import com.sante.priceindex.ui.components.SanteScaffold
import com.sante.priceindex.utils.formatMoney
import com.sante.priceindex.viewmodel.CalculatorViewModel

@Composable
fun CalculatorScreen(
    onBack: () -> Unit,
    viewModel: CalculatorViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    SanteScaffold(title = "Profit Calculator", onBack = onBack) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CalculatorFields(state.input, viewModel::updateInput)
            Button(onClick = viewModel::calculate, modifier = Modifier.fillMaxWidth()) {
                Text("Calculate Selling Price")
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = viewModel::reset, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.Refresh, contentDescription = null)
                    Text(" Reset")
                }
                Button(onClick = viewModel::saveCalculation, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Filled.Save, contentDescription = null)
                    Text(" Save")
                }
            }
            Button(
                onClick = {
                    val uri = viewModel.exportPdf(context) ?: return@Button
                    val share = Intent(Intent.ACTION_SEND).apply {
                        type = "application/pdf"
                        putExtra(Intent.EXTRA_STREAM, uri)
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    }
                    context.startActivity(Intent.createChooser(share, "Share Sante report"))
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Filled.PictureAsPdf, contentDescription = null)
                Text(" Export PDF")
            }
            state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            state.message?.let { Text(it, color = MaterialTheme.colorScheme.primary) }
            state.result?.let { ResultCard(it) }
        }
    }
}

@Composable
private fun CalculatorFields(input: CalculationInput, onChange: (CalculationInput) -> Unit) {
    LargeField(input.productName, "Product Name") { onChange(input.copy(productName = it)) }
    LargeField(input.wholesalePrice, "Wholesale Price", true) { onChange(input.copy(wholesalePrice = it)) }
    LargeField(input.transportCost, "Transport Cost", true) { onChange(input.copy(transportCost = it)) }
    LargeField(input.wastePercentage, "Waste Percentage", true) { onChange(input.copy(wastePercentage = it)) }
    LargeField(input.desiredProfitPercentage, "Desired Profit Percentage", true) {
        onChange(input.copy(desiredProfitPercentage = it))
    }
    LargeField(input.quantityPurchased, "Quantity Purchased", true) {
        onChange(input.copy(quantityPurchased = it))
    }
}

@Composable
private fun LargeField(value: String, label: String, number: Boolean = false, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyLarge,
        keyboardOptions = KeyboardOptions(keyboardType = if (number) KeyboardType.Decimal else KeyboardType.Text),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun ResultCard(result: CalculationResult) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Recommended Selling Price", style = MaterialTheme.typography.titleLarge)
            Text("₹${result.recommendedRetailPrice.formatMoney()}/kg", style = MaterialTheme.typography.headlineLarge)
            ResultRow("Expected Profit", result.expectedProfit)
            ResultRow("Net Profit", result.netProfit)
            ResultRow("Gross Sales", result.grossSales)
            ResultRow("Effective Cost", result.effectiveCost)
        }
    }
}

@Composable
private fun ResultRow(label: String, value: Double) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Text("₹${value.formatMoney()}", style = MaterialTheme.typography.bodyLarge)
    }
}
