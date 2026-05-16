package com.sante.priceindex.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sante.priceindex.models.MandiPrice
import com.sante.priceindex.models.PriceTrend
import com.sante.priceindex.ui.components.SanteScaffold
import com.sante.priceindex.utils.formatMoney
import com.sante.priceindex.viewmodel.MandiPricesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MandiPricesScreen(
    onBack: () -> Unit,
    viewModel: MandiPricesViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    SanteScaffold(title = "Today's Mandi Prices", onBack = onBack) { padding ->
        PullToRefreshBox(
            isRefreshing = state.isRefreshing,
            onRefresh = viewModel::refresh,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = viewModel::onQueryChange,
                    label = { Text("Search product") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                state.message?.let {
                    Text(it, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodyLarge)
                }
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(state.prices, key = { it.id }) { price ->
                        MandiPriceCard(price)
                    }
                }
            }
        }
    }
}

@Composable
private fun MandiPriceCard(price: MandiPrice) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(18.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(price.productName, style = MaterialTheme.typography.titleLarge)
                Text("Updated ${price.updatedAt.ifBlank { "recently" }}", style = MaterialTheme.typography.bodyLarge)
                if (price.isCached) Text("Offline cache", color = MaterialTheme.colorScheme.primary)
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("₹${price.price.formatMoney()}/kg", style = MaterialTheme.typography.headlineMedium)
                val icon = when (price.trend) {
                    PriceTrend.UP -> Icons.Filled.ArrowUpward
                    PriceTrend.DOWN -> Icons.Filled.ArrowDownward
                    PriceTrend.STABLE -> Icons.Filled.Remove
                }
                val color = when (price.trend) {
                    PriceTrend.UP -> Color(0xFFD32F2F)
                    PriceTrend.DOWN -> Color(0xFF2E7D32)
                    PriceTrend.STABLE -> MaterialTheme.colorScheme.primary
                }
                Icon(icon, contentDescription = price.trend.name, tint = color)
            }
        }
    }
}
