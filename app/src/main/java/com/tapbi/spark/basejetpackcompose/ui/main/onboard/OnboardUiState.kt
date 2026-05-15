package com.tapbi.spark.basejetpackcompose.ui.main.onboard

import com.tapbi.spark.basejetpackcompose.common.models.Onboard


data class OnboardUiState(
    val nextScreen: Boolean = false,
    val data: List<Onboard>
) {
    companion object {
        val EMPTY =
            OnboardUiState(data = listOf())

    }
}
