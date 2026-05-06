package com.tapbi.spark.basejetpackcompose.utils

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

object ShapeProvider {
    fun getRound(size: Dp): RoundedCornerShape {
        return RoundedCornerShape(
            topStart = size,
            topEnd = size,
            bottomStart = size,
            bottomEnd = size
        )
    }

    fun getBottomRound(size: Dp): RoundedCornerShape {
        return RoundedCornerShape(
            topStart = 0.dp,
            topEnd = 0.dp,
            bottomStart = size,
            bottomEnd = size
        )
    }

    fun getTopRound(size: Dp): RoundedCornerShape {
        return RoundedCornerShape(
            topStart = size,
            topEnd = size,
            bottomStart = 0.dp,
            bottomEnd = 0.dp
        )
    }
}