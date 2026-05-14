package com.tapbi.spark.basejetpackcompose.ui.main.splash

import com.ironman.spark.billing.BillingManager


data class SplashUiState(
    val isPremium: Boolean = BillingManager.isPremium,
    val initConsentStarted: Boolean = false,
    val nextScreen: Boolean = false,
    val adInitRequestId: Long = 0L,
    val startTime: Long
) {
    companion object {
        val EMPTY =
            SplashUiState(
                startTime = System.currentTimeMillis(),
            )

    }
}
