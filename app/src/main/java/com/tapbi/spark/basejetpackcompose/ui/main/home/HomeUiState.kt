package com.tapbi.spark.basejetpackcompose.ui.main.home

import com.tapbi.spark.basejetpackcompose.manager.ContentState

data class HomeUiState(
    val contentState: ContentState,
    val data: List<ItemViewState>,
    val enableButton: Boolean,
) {
    companion object {
        val EMPTY =
            HomeUiState(
                contentState = ContentState.LOADING,
                data = loadingData(),
                enableButton = false
            )

        private fun loadingData() = listOf(
            ItemViewState(
                name = "name",
                age = "age",
            ),
            ItemViewState(
                name = "name",
                age = "age",
            ),
        )
    }
}

data class ItemViewState(
    val name: String,
    val age: String,
)