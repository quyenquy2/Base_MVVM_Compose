package com.tapbi.spark.ads_sdk.screen

import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.google.android.ads.nativetemplates.OnDecorationAds
import com.ironman.trueads.common.Common
import com.ironman.trueads.compose.BannerAdCompose
import com.ironman.trueads.compose.NativeAdNoMediaCompose
import com.tapbi.spark.ads_sdk.R
import com.tapbi.spark.ads_sdk.feature.AdsUiState
import timber.log.Timber

@Composable
fun ViewAdsNativeLanguageScreen(appCompatActivity: AppCompatActivity?, adsUiState: AdsUiState) {
    if (appCompatActivity == null || !adsUiState.showAds) return
    val nativeMap = remember(appCompatActivity) {
        Common.getMapIdAdmobApplovin(
            appCompatActivity,
            R.array.admob_native_language,
            R.array.applovin_native_language
        )
    }
    NativeAdNoMediaCompose(
        modifier = Modifier.fillMaxWidth(),
        activity = appCompatActivity,
        idNativeMap = nativeMap,
        templateLayoutId = R.layout.gnt_admob_native_layout_no_media_3,
        tag = stringResource(R.string.tag_native_language),
        remoteConfigReloadKey = adsUiState.reloadKey,
        onDecorationAds = object : OnDecorationAds {
            override fun onDecoration(network: String?) {
                // custom layout (background,text,...)
            }

        })
}

@Composable
fun ViewAdsNativeFullLanguageScreen(
    appCompatActivity: AppCompatActivity?,
    adsUiState: AdsUiState,
    closeAds: () -> Unit
) {
    if (appCompatActivity == null || !adsUiState.showAds) return
    Timber.e("HaiPd ViewAdsNativeFullLanguageScreen: ${adsUiState.showAds}")
    val nativeMap = remember(appCompatActivity) {
        Common.getMapIdAdmobApplovin(
            appCompatActivity,
            R.array.admob_native_language,
            R.array.applovin_native_language
        )
    }
    NativeAdNoMediaCompose(
        modifier = Modifier.fillMaxSize(),
        activity = appCompatActivity,
        idNativeMap = nativeMap,
        templateLayoutId = R.layout.admob_native_layout_full,
        tag = stringResource(R.string.tag_native_language),
        remoteConfigReloadKey = adsUiState.reloadKey, onTemplateViewReady = {
            it.setOnClickCloseAdsListener(R.id.imgExit, {
                closeAds.invoke()
            })
        })
}

@Composable
fun ViewAdsBannerLanguageScreen(appCompatActivity: AppCompatActivity?, adsUiState: AdsUiState) {
    if (appCompatActivity == null) return
    val bannerMap = remember(appCompatActivity) {
        hashMapOf(
            Common.ADS_NET_WORK_ADMOB to appCompatActivity.resources.getResourceEntryName(R.string.admob_banner_language),
            Common.ADS_NET_WORK_APPLOVIN to appCompatActivity.resources.getResourceEntryName(R.string.applovin_banner_language)
        )
    }
    BannerAdCompose(
        activity = appCompatActivity,
        idBannerMap = bannerMap,
        modifier = Modifier.fillMaxWidth(),
        tag = stringResource(R.string.tag_banner_language),
        isAdaptive = true,
        isCollapsible = true,
        showAds = adsUiState.showAds
    )
}