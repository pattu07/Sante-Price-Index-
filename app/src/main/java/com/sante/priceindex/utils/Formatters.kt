package com.sante.priceindex.utils

fun Double.formatMoney(): String = if (this % 1.0 == 0.0) {
    toInt().toString()
} else {
    "%.2f".format(this)
}
