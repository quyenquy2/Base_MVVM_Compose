package com.tapbi.spark.basejetpackcompose.ui.main.splash


data class SplashUiState(
    val nextScreen: Boolean = false,
    val isVideoEnd: Boolean = false,
    val splashVisible: Boolean = false
) {
    companion object {
        val EMPTY =
            SplashUiState()

    }
}
