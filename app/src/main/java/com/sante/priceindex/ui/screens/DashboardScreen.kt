package com.sante.priceindex.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.ViewCarousel
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.sante.priceindex.navigation.Routes
import com.sante.priceindex.ui.components.SanteScaffold

private data class DashboardItem(val title: String, val route: String, val icon: ImageVector)

@Composable
fun DashboardScreen(onNavigate: (String) -> Unit) {
    val items = listOf(
        DashboardItem("Today's Mandi Prices", Routes.MandiPrices, Icons.Filled.Store),
        DashboardItem("Profit Calculator", Routes.Calculator, Icons.Filled.Calculate),
        DashboardItem("Digital Price Board", Routes.PriceBoard, Icons.Filled.ViewCarousel),
        DashboardItem("Price Trends", Routes.Trends, Icons.Filled.Analytics),
        DashboardItem("Saved Reports", Routes.Reports, Icons.Filled.History)
    )
    SanteScaffold(title = "Sante Dashboard") { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(items) { item ->
                Card(
                    onClick = { onNavigate(item.route) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(3.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(item.icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(item.title, style = MaterialTheme.typography.titleLarge)
                    }
                }
            }
        }
    }
}
