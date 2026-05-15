package com.tapbi.spark.basejetpackcompose.ui.main.home

import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tapbi.spark.ads_sdk.screen.ViewAdsNativeHomeScreen
import com.tapbi.spark.basejetpackcompose.data.model.PagesTemplate
import com.tapbi.spark.basejetpackcompose.data.model.ResultListPageTemplate
import com.tapbi.spark.ui_common_sdk.components.ContentState
import com.tapbi.spark.ui_common_sdk.components.ui.ImageData
import com.tapbi.spark.ui_common_sdk.foundation.AppTheme
import com.tapbi.spark.ui_common_sdk.foundation.ShapeApp
import com.tapbi.spark.ui_common_sdk.foundation.grid_x2
import com.tapbi.spark.ui_common_sdk.foundation.grid_x2_25
import timber.log.Timber

@Composable
fun HomeScreen(viewModel: HomeViewModel, isPro: Boolean) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle().value
    val context = LocalContext.current
    val activity = context as? AppCompatActivity
    Column(modifier = Modifier.fillMaxSize()) {
        Button(
            modifier = Modifier
                .fillMaxWidth(fraction = 0.4f)
                .align(Alignment.CenterHorizontally),
            onClick = {
                viewModel.showPremiumScreen()
            }) {
            Text("premium")
        }
        StateData(uiState.data, modifier = Modifier.weight(1f))
        ViewAdsNativeHomeScreen(isPro, activity)
    }

}

@Composable
fun StateData(data: ResultListPageTemplate, modifier: Modifier = Modifier) {
    when (data.status) {
        is ContentState.ERROR -> {
            Timber.e("HaiPd StateData: ERROR")
        }

        is ContentState.LOADED -> {
            ShowListImage(modifier, data.list)
        }

        else -> {
            Timber.e("HaiPd StateData: LOADING")
        }
    }
}

@Composable
fun ShowListImage(
    modifier: Modifier = Modifier,
    list: List<PagesTemplate>
) {
    if (list.isNotEmpty()) {

        LazyColumn(
            modifier = modifier
                .fillMaxWidth()
                .padding(grid_x2)
                .background(
                    color = AppTheme.color.colorBgLanguage,
                    shape = RoundedCornerShape(grid_x2)
                )
        ) {
            itemsIndexed(
                items = list,
                key = { _, item -> item.id }
            ) { _, template ->
                ImageItem(
                    template = template,
                    onClick = {

                    }
                )
            }
        }
    }
}

@Composable
private fun ImageItem(
    template: PagesTemplate,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        ImageData(
            modifier = Modifier
                .padding(grid_x2_25)
                .aspectRatio(1f)
                .clip(ShapeApp.medium),
            data = template.thumbs[0]
        )
    }
}

