package com.tapbi.spark.basejetpackcompose.ui.main.splash

import com.ironman.spark.billing.BillingManager


data class SplashUiState(
    val timeAnimation: Long = 2000L,
    val isPremium: Boolean = BillingManager.isPremium,
    val nextScreen: Boolean = false,
    val startTime: Long
) {
    companion object {
        val EMPTY =
            SplashUiState(
                startTime = System.currentTimeMillis(),
            )

    }
}
