package com.tapbi.spark.basejetpackcompose.extension

import com.tapbi.spark.ads_sdk.feature.initAdAndLoadAds
import com.tapbi.spark.basejetpackcompose.App
import com.tapbi.spark.basejetpackcompose.ui.main.MainActivity

fun MainActivity.initAdAndLoadAds(
    nextScreen: (() -> Unit)? = null,
    loadAdsOpen: (() -> Unit)? = null
) {
    runOnUiThread { initAdAndLoadAds(this, App.instance, nextScreen, loadAdsOpen) }
}