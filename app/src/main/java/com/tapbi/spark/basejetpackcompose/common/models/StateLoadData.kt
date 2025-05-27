package com.tapbi.spark.basejetpackcompose.common.models

import com.tapbi.spark.basejetpackcompose.data.model.Category

sealed class StateLoadData {
    var category: List<Category> = arrayListOf()
    class Loading : StateLoadData()
    class Finish : StateLoadData()
    class Error : StateLoadData()
}