package com.tapbi.spark.basejetpackcompose.ui.main.premium


data class PremiumUiState(
    val priceMonthly: String = "",
    val priceYearly: String = "",
    val priceLifeTime: String = "",
) {
    companion object {
        val EMPTY =
            PremiumUiState()

    }
}
