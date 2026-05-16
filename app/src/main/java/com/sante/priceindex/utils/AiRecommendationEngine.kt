package com.sante.priceindex.utils

import com.sante.priceindex.models.TrendPoint

object AiRecommendationEngine {
    fun recommendation(product: String, points: List<TrendPoint>): String {
        if (points.size < 2) return "$product price stable"
        val today = points.last().price
        val yesterday = points[points.lastIndex - 1].price
        return if (today > yesterday) {
            "$product prices likely rising tomorrow."
        } else {
            "$product prices stable. Sell at normal margin."
        }
    }

    fun predictedDirection(points: List<TrendPoint>): String {
        if (points.size < 2) return "Stable"
        return if (points.last().price > points[points.lastIndex - 1].price) "Rise" else "Stable"
    }
}
