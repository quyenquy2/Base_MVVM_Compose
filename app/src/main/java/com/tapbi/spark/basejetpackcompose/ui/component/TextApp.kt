package com.tapbi.spark.basejetpackcompose.ui.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.tapbi.spark.basejetpackcompose.ui.theme.AppTheme

@Composable
fun NormalText(
    modifier: Modifier = Modifier,
    text: String,
    color: Color = AppTheme.color.colorWhite,
    textAlign: TextAlign = TextAlign.Start,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Ellipsis,
) {
    Text(
        modifier = modifier,
        text = text,
        color = color,
        style =
            AppTheme.typography.normal,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow,
    )
}

