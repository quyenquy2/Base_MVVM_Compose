package com.tapbi.spark.basejetpackcompose.ui.component

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import com.google.accompanist.placeholder.PlaceholderHighlight
import com.google.accompanist.placeholder.material.placeholder
import com.google.accompanist.placeholder.material.shimmer
import com.tapbi.spark.basejetpackcompose.manager.ContentState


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
    ).animateContentSize()