package com.tapbi.spark.ui_common_sdk.extension

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shape
import com.google.accompanist.placeholder.PlaceholderHighlight
import com.google.accompanist.placeholder.material.placeholder
import com.google.accompanist.placeholder.material.shimmer
import com.tapbi.spark.ui_common_sdk.components.ContentState
import com.tapbi.spark.ui_common_sdk.foundation.AppTheme
import com.tapbi.spark.ui_common_sdk.foundation.grid_x1_5

fun Modifier.shimmerPlaceholder(
    shape: Shape = RoundedCornerShape(grid_x1_5)
): Modifier = composed {
    val transition = rememberInfiniteTransition(label = "")

    val translateAnim = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1200,
                easing = LinearEasing
            )
        ),
        label = ""
    )

    val brush = Brush.linearGradient(
        colors = listOf(
            AppTheme.color.colorWhite,
            AppTheme.color.colorFFD755
        ),
        start = Offset.Zero,
        end = Offset(translateAnim.value, translateAnim.value)
    )

    this
        .clip(shape)
        .background(brush)
}

@Composable
fun Modifier.shimmerPlaceholder(
    state: ContentState,
    shape: Shape? = null,
) = this
    .placeholder(
        state.isLoading,
        shape = shape,
        highlight = PlaceholderHighlight.shimmer(),
        placeholderFadeTransitionSpec = { tween(300) },
        contentFadeTransitionSpec = { tween(300) },
    )
    .animateContentSize()

