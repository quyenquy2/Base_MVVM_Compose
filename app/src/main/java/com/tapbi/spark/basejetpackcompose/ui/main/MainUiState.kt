package com.tapbi.spark.basejetpackcompose.ui.main


data class MainUiState(
    val isPro: Boolean = false,
    val onPurchased: Boolean = false,
) {
    companion object {
        val EMPTY =
            MainUiState()
    }
}
