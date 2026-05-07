package com.tapbi.spark.basejetpackcompose.ui.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.tapbi.spark.basejetpackcompose.ui.theme.AppTheme

@Composable
fun NormalText(
    modifier: Modifier = Modifier,
    text: String,
    style: TextStyle = AppTheme.typography.normal,
    color: Color = AppTheme.color.colorWhite,
    overflow: TextOverflow = TextOverflow.Clip,
) {
    Text(
        modifier = modifier,
        text = text,
        color = color,
        style = style,
        overflow = overflow
    )
}
