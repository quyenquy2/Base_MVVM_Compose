package com.tapbi.spark.basejetpackcompose.common.models

sealed class LoadDataState {
    object LOADING : LoadDataState()
    object ERROR : LoadDataState()
    object SUCCESS : LoadDataState()
}