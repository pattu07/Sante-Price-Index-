package com.sante.priceindex.utils

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.net.Uri
import androidx.core.content.FileProvider
import com.sante.priceindex.models.CalculationResult
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PdfExportUtil {
    fun exportCalculation(context: Context, result: CalculationResult): Uri {
        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = document.startPage(pageInfo)
        val canvas = page.canvas
        val titlePaint = Paint().apply {
            textSize = 24f
            isFakeBoldText = true
        }
        val bodyPaint = Paint().apply { textSize = 16f }

        canvas.drawText("Sante-Price Index Report", 40f, 60f, titlePaint)
        val rows = listOf(
            "Product: ${result.productName}",
            "Recommended Selling Price: Rs ${result.recommendedRetailPrice.formatMoney()} / kg",
            "Effective Cost: Rs ${result.effectiveCost.formatMoney()}",
            "Quantity: ${result.quantity.formatMoney()}",
            "Gross Sales: Rs ${result.grossSales.formatMoney()}",
            "Expected Profit: Rs ${result.expectedProfit.formatMoney()}",
            "Net Profit: Rs ${result.netProfit.formatMoney()}",
            "Generated: ${SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(result.savedAt))}"
        )
        rows.forEachIndexed { index, row ->
            canvas.drawText(row, 40f, 110f + index * 34f, bodyPaint)
        }
        document.finishPage(page)

        val dir = File(context.cacheDir, "reports").apply { mkdirs() }
        val file = File(dir, "sante-report-${System.currentTimeMillis()}.pdf")
        FileOutputStream(file).use { document.writeTo(it) }
        document.close()
        return FileProvider.getUriForFile(context, "${context.packageName}.provider", file)
    }
}
