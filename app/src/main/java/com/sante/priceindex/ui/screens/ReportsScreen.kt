package com.sante.priceindex.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sante.priceindex.room.CalculationReportEntity
import com.sante.priceindex.ui.components.SanteScaffold
import com.sante.priceindex.utils.formatMoney
import com.sante.priceindex.viewmodel.ReportsViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ReportsScreen(
    onBack: () -> Unit,
    viewModel: ReportsViewModel = hiltViewModel()
) {
    val reports by viewModel.reports.collectAsStateWithLifecycle()
    val context = LocalContext.current
    SanteScaffold(title = "Saved Reports", onBack = onBack) { padding ->
        if (reports.isEmpty()) {
            Column(Modifier.padding(padding).padding(24.dp)) {
                Text("No saved reports yet", style = MaterialTheme.typography.titleLarge)
                Text("Use Profit Calculator and tap Save.", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(reports, key = { it.id }) { report ->
                    ReportCard(
                        report = report,
                        onDelete = { viewModel.delete(report) },
                        onExport = {
                            val uri = viewModel.export(context, report)
                            val share = Intent(Intent.ACTION_SEND).apply {
                                type = "application/pdf"
                                putExtra(Intent.EXTRA_STREAM, uri)
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            }
                            context.startActivity(Intent.createChooser(share, "Share report"))
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ReportCard(report: CalculationReportEntity, onDelete: () -> Unit, onExport: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text(report.productName, style = MaterialTheme.typography.titleLarge)
                    Text(SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(report.savedAt)))
                }
                Row {
                    IconButton(onClick = onExport) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = "Export PDF")
                    }
                    IconButton(onClick = onExport) {
                        Icon(Icons.Filled.Share, contentDescription = "Share report")
                    }
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete report")
                    }
                }
            }
            Text("Selling price ₹${report.recommendedRetailPrice.formatMoney()}/kg", style = MaterialTheme.typography.bodyLarge)
            Text("Net profit ₹${report.netProfit.formatMoney()}", style = MaterialTheme.typography.bodyLarge)
        }
    }
}
