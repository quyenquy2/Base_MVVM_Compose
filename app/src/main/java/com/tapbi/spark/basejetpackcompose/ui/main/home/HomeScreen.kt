package com.tapbi.spark.basejetpackcompose.ui.main.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.tapbi.spark.basejetpackcompose.common.models.LoadDataState
import com.tapbi.spark.basejetpackcompose.data.model.ResultListPageTemplate
import com.tapbi.spark.ui_common_sdk.components.ContentState
import com.tapbi.spark.ui_common_sdk.components.ui.ImageData
import com.tapbi.spark.ui_common_sdk.components.ui.NormalText
import com.tapbi.spark.ui_common_sdk.extension.rippleClickable
import com.tapbi.spark.ui_common_sdk.extension.shimmerPlaceholder
import com.tapbi.spark.ui_common_sdk.foundation.AppTheme
import com.tapbi.spark.ui_common_sdk.foundation.grid_x2
import com.tapbi.spark.ui_common_sdk.foundation.grid_x6_25
import timber.log.Timber

@Composable
fun HomeScreen(navController: NavController) {
    val viewModel = hiltViewModel<HomeViewModel>()
//    LaunchedEffect(Unit) {
//        viewModel.getData()
//    }
//    val stateLoadData by viewModel.stateLoadData.collectAsState()
//    Column(modifier = Modifier.fillMaxSize()) { StateData(stateLoadData) }
    BodyView(
        uiState = viewModel.uiState,
        onButtonClick = viewModel::onButtonClick,
    )
}

@Composable
fun StateData(data: ResultListPageTemplate) {
    when (data.status) {
        is LoadDataState.ERROR -> {
            Timber.e("HaiPd StateData: ERROR")
        }

        is LoadDataState.SUCCESS -> {
            Timber.e("HaiPd StateData: SUCCESS ${data.list.size}")
        }

        else -> {
            Timber.e("HaiPd StateData: LOADING")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Preview() {
    HomeScreen(rememberNavController())
}

// TODO: Hoangld
@Composable
private fun BodyView(uiState: HomeUiState, onButtonClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = grid_x2)
    ) {
        LazyColumn(
            Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(grid_x2)
        ) {
            items(uiState.data) { item ->
                ItemView(item, uiState.contentState)
            }
        }

        NormalText(
            modifier = Modifier
                .fillMaxWidth()
                .height(grid_x6_25)
                .rippleClickable(bounded = true) { onButtonClick() }, text = "Button"
        )
    }
}


@Preview(showBackground = true, showSystemUi = false)
@Composable
private fun BodyViewPreview() {
    BodyView(uiState = HomeUiState.EMPTY, onButtonClick = {})
}

@Composable
private fun ItemView(item: ItemViewState, contentState: ContentState) {
    Column(modifier = Modifier
        .fillMaxWidth()
        .background(AppTheme.color.colorWhite)) {
        NormalText(
            modifier = Modifier
                .fillMaxWidth()
                .shimmerPlaceholder(contentState),
            text = item.name,
        )
        NormalText(
            modifier = Modifier
                .fillMaxWidth()
                .shimmerPlaceholder(contentState),
            text = item.age,
        )

        ImageData(
            data = AppTheme.drawable.icDone,
        )
    }
}