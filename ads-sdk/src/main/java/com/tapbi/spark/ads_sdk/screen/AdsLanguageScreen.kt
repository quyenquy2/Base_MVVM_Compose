package com.tapbi.spark.ads_sdk.screen

import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.tapbi.spark.ads_sdk.R
import com.tapbi.spark.ads_sdk.view.ViewAdsBanner
import com.tapbi.spark.ads_sdk.view.ViewAdsNative

@Composable
fun ViewAdsNativeLanguageScreen(isPremium: Boolean, appCompatActivity: AppCompatActivity?) {
    if (isPremium || appCompatActivity == null) return
    ViewAdsNative(
        modifier = Modifier.fillMaxWidth(),
        appCompatActivity = appCompatActivity,
        tagAds = stringResource(R.string.tag_native_language),
        idAdmob = R.array.admob_native_language,
        idApplovin = R.array.applovin_native_language
    )
}

@Composable
fun ViewAdsBannerLanguageScreen(isPremium: Boolean, appCompatActivity: AppCompatActivity?) {
    if (isPremium || appCompatActivity == null) return
    ViewAdsBanner(
        modifier = Modifier.fillMaxWidth(),
        appCompatActivity = appCompatActivity,
        tagAds = stringResource(R.string.tag_banner_language),
        idAdmob = appCompatActivity.resources
            .getResourceEntryName(R.string.admob_banner_language),
        idApplovin = appCompatActivity.resources
            .getResourceEntryName(R.string.applovin_banner_language)
    )
}