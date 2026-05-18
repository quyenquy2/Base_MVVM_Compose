package com.tapbi.spark.ads_sdk.screen

import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.google.android.ads.nativetemplates.OnDecorationAds
import com.ironman.trueads.common.Common
import com.ironman.trueads.compose.NativeAdNoMediaCompose
import com.tapbi.spark.ads_sdk.R


@Composable
fun ViewAdsNativeHomeScreen(isPremium: Boolean, appCompatActivity: AppCompatActivity?) {
    if (appCompatActivity == null) return
    val nativeMap = remember(appCompatActivity) {
        Common.getMapIdAdmobApplovin(
            appCompatActivity,
            R.array.admob_native_home,
            R.array.applovin_native_home
        )
    }
    NativeAdNoMediaCompose(
        modifier = Modifier.fillMaxWidth(),
        showAds = !isPremium,
        activity = appCompatActivity,
        idNativeMap = nativeMap,
        templateLayoutId = R.layout.gnt_admob_native_layout_no_media_3,
        tag = stringResource(R.string.tag_native_home),
        onDecorationAds = object : OnDecorationAds {
            override fun onDecoration(network: String?) {
                // custom layout (background,text,...)
            }

        })
}