package com.tapbi.spark.basejetpackcompose.ui.main.home

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.tapbi.spark.basejetpackcompose.common.models.LoadDataState
import com.tapbi.spark.basejetpackcompose.data.model.ResultListPageTemplate

@Composable
fun HomeScreen(navController: NavController) {
    val viewModel = hiltViewModel<HomeViewModel>()
    LaunchedEffect(Unit) {
        viewModel.getData()
    }
    val stateLoadData by viewModel.stateLoadData.collectAsState()
    Column(modifier = Modifier.fillMaxSize()) { StateData(stateLoadData) }
}

@Composable
fun StateData(data: ResultListPageTemplate) {
    when (data.status) {
        is LoadDataState.ERROR -> {
            Log.e("HaiPd", "StateData: Error")
        }

        is LoadDataState.SUCCESS -> {
            Log.e("HaiPd", "StateData: Finish" + data.list)
        }

        else -> {
            Log.e("HaiPd", "StateData: Loading")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Preview() {
    HomeScreen(rememberNavController())
}