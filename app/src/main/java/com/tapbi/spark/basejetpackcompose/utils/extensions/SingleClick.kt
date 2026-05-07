package com.tapbi.spark.basejetpackcompose.utils.extensions

import kotlin.math.abs

private var lastClick = 0L
const val TIME_DISTANCE_SHORT_CLICK = 300
const val TIME_DISTANCE_LONG_CLICK = 600
const val ALPHA_TOUCH_CLICK = 0.5f

fun singleClick(
    timeDistance: Int = TIME_DISTANCE_SHORT_CLICK,
    onSingleClick: () -> Unit,
) {
    if (abs(System.currentTimeMillis() - lastClick) < timeDistance) {
        return
    }
    lastClick = System.currentTimeMillis()
    onSingleClick()
}

fun singleLongClick(singleLongClick: () -> Unit) {
    if (abs(System.currentTimeMillis() - lastClick) < TIME_DISTANCE_LONG_CLICK) {
        return
    }
    lastClick = System.currentTimeMillis()
    singleLongClick()
}
