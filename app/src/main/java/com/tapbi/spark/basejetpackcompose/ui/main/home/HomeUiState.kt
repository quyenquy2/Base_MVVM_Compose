package com.tapbi.spark.basejetpackcompose.ui.main.home

import com.tapbi.spark.basejetpackcompose.data.model.ResultListPageTemplate
import com.tapbi.spark.ui_common_sdk.components.ContentState


data class HomeUiState(
    val data: ResultListPageTemplate
) {
    companion object {
        val EMPTY =
            HomeUiState(
                data = ResultListPageTemplate(ContentState.LOADING, listOf())
            )

    }
}
