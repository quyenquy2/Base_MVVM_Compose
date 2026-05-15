package com.tapbi.spark.ads_sdk.screen

import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.tapbi.spark.ads_sdk.R
import com.tapbi.spark.ads_sdk.view.ViewAdsNative


@Composable
fun ViewAdsNativeHomeScreen(isPremium: Boolean, appCompatActivity: AppCompatActivity?) {
    if (isPremium || appCompatActivity == null) return
    ViewAdsNative(
        modifier = Modifier.fillMaxWidth(),
        appCompatActivity = appCompatActivity,
        tagAds = stringResource(R.string.tag_native_home),
        idAdmob = R.array.admob_native_home,
        idApplovin = R.array.applovin_native_home
    )
}