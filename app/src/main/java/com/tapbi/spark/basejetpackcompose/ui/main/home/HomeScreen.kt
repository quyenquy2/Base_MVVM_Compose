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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.tapbi.spark.basejetpackcompose.common.models.StateLoadData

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
fun StateData(state: StateLoadData) {
    if (state is StateLoadData.Error) {
        Log.e("HaiPd", "StateData: Error" )
    }else if(state is StateLoadData.Finish){
        Log.e("HaiPd", "StateData: Finish"+state.category.size )
    }else{
        Log.e("HaiPd", "StateData: Loading" )
    }
}


@Preview(showBackground = true)
@Composable
fun Preview() {
    HomeScreen(rememberNavController())
}