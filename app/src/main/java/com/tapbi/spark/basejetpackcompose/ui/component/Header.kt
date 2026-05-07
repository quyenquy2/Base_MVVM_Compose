package com.tapbi.spark.basejetpackcompose.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.tapbi.spark.basejetpackcompose.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BaseHeader(
    title: String,
    iconBack: Int,
    iconFinish: Int,
    actionBack: () -> Unit,
    actionFinish: () -> Unit
) {
    CenterAlignedTopAppBar(
        title = {
            NormalText(
                text = title,
                color = Color.White,
                style = AppTheme.typography.semiBold
            )
        },
        navigationIcon = {
            Image(
                modifier = Modifier
                    .clickable { actionBack.invoke() }
                    .padding(8.dp),
                painter = painterResource(id = iconBack),
                contentDescription = "Back",
                contentScale = ContentScale.Fit
            )
        },
        actions = {
            IconButton(onClick = { actionFinish.invoke() }) {
                Image(
                    painter = painterResource(id = iconFinish),
                    contentDescription = "Finish",
                    contentScale = ContentScale.Fit
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = AppTheme.color.colorBlack),
        windowInsets = WindowInsets(0)
    )
}