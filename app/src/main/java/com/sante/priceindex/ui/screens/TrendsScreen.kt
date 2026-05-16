package com.sante.priceindex.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sante.priceindex.models.TrendPoint
import com.sante.priceindex.ui.components.SanteScaffold
import com.sante.priceindex.ui.theme.SanteGreen
import com.sante.priceindex.ui.theme.SanteYellow
import com.sante.priceindex.utils.AiRecommendationEngine
import com.sante.priceindex.utils.formatMoney
import com.sante.priceindex.viewmodel.TrendsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrendsScreen(
    onBack: () -> Unit,
    viewModel: TrendsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var expanded by remember { mutableStateOf(false) }

    SanteScaffold(title = "Price Trends", onBack = onBack) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                OutlinedTextField(
                    value = state.selectedProduct,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Product") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable, enabled = true).fillMaxWidth()
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    state.products.forEach { product ->
                        DropdownMenuItem(
                            text = { Text(product) },
                            onClick = {
                                expanded = false
                                viewModel.selectProduct(product)
                            }
                        )
                    }
                }
            }
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("7-day mandi price", style = MaterialTheme.typography.titleLarge)
                    TrendChart(state.points)
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        state.points.forEach { Text(it.dayLabel) }
                    }
                }
            }
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Prediction: ${AiRecommendationEngine.predictedDirection(state.points)}", style = MaterialTheme.typography.titleLarge)
                    Text(state.recommendation, style = MaterialTheme.typography.bodyLarge)
                    Text("Simple AI compares today's price with yesterday's price.", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
private fun TrendChart(points: List<TrendPoint>) {
    val lineColor = MaterialTheme.colorScheme.primary
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
    ) {
        if (points.size < 2) return@Canvas
        val max = points.maxOf { it.price }
        val min = points.minOf { it.price }
        val range = (max - min).coerceAtLeast(1.0)
        val stepX = size.width / (points.size - 1)
        val plotted = points.mapIndexed { index, point ->
            val x = index * stepX
            val y = size.height - (((point.price - min) / range).toFloat() * (size.height - 36f)) - 18f
            Offset(x, y)
        }
        plotted.zipWithNext().forEach { (start, end) ->
            drawLine(lineColor, start, end, strokeWidth = 8f, cap = StrokeCap.Round)
        }
        plotted.forEachIndexed { index, offset ->
            drawCircle(SanteYellow, 11f, offset)
            drawCircle(SanteGreen, 11f, offset, style = Stroke(width = 3f))
            drawContext.canvas.nativeCanvas.drawText(
                "₹${points[index].price.formatMoney()}",
                offset.x.coerceAtMost(size.width - 56f),
                (offset.y - 16f).coerceAtLeast(18f),
                android.graphics.Paint().apply {
                    color = android.graphics.Color.WHITE
                    textSize = 28f
                    isFakeBoldText = true
                }
            )
        }
    }
}
