package com.tapbi.spark.basejetpackcompose.ui.main.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.tapbi.spark.basejetpackcompose.data.model.ResultListPageTemplate
import com.tapbi.spark.ui_common_sdk.components.ContentState
import timber.log.Timber

@Composable
fun HomeScreen(navController: NavController) {
    val viewModel = hiltViewModel<HomeViewModel>()
    LaunchedEffect(Unit) {
        viewModel.fetchData()
    }
    val uiState = viewModel.uiState
    Column(modifier = Modifier.fillMaxSize()) { StateData(uiState.data) }

}

@Composable
fun StateData(data: ResultListPageTemplate) {
    when (data.status) {
        is ContentState.ERROR -> {
            Timber.e("HaiPd StateData: ERROR")
        }

        is ContentState.LOADED -> {
            Timber.e("HaiPd StateData: SUCCESS ${data.list.size}")
        }

        else -> {
            Timber.e("HaiPd StateData: LOADING")
        }
    }
}

