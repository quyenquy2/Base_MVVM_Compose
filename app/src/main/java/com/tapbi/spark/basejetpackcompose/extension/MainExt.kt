package com.tapbi.spark.basejetpackcompose.extension

import com.tapbi.spark.ads_sdk.feature.initWaitingBillingAndRemoteConfig
import com.tapbi.spark.basejetpackcompose.App
import com.tapbi.spark.basejetpackcompose.ui.main.MainActivity

fun MainActivity.initAdsAndLoadAds(
    nextScreen: (() -> Unit)? = null,
    loadAdsOpen: (() -> Unit)? = null
) {
    runOnUiThread {
        initWaitingBillingAndRemoteConfig(
            this,
            App.instance,
            nextScreen,
            loadAdsOpen,
        )
    }
}