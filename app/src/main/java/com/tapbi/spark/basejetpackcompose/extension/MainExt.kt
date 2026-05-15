package com.tapbi.spark.basejetpackcompose.extension

import android.widget.Toast
import com.tapbi.spark.ads_sdk.feature.initAdAndLoadAds
import com.tapbi.spark.basejetpackcompose.App
import com.tapbi.spark.basejetpackcompose.ui.main.MainActivity

fun MainActivity.initAdAndLoadAds(
    nextScreen: () -> Unit,
    loadAdsOpen: () -> Unit
) {
    runOnUiThread { initAdAndLoadAds(this, App.instance, nextScreen, loadAdsOpen) }
}