package com.tapbi.spark.ads_sdk.view

import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.ads.nativetemplates.AdsFrameLayout
import com.google.android.ads.nativetemplates.TemplateViewMultiAds
import com.tapbi.spark.ads_sdk.R
import com.tapbi.spark.ads_sdk.feature.showAdsBanner
import com.tapbi.spark.ads_sdk.feature.showAdsNative

@Composable
internal fun ViewAdsNative(
    idAdmob: Int,
    idApplovin: Int,
    appCompatActivity: AppCompatActivity,
    modifier: Modifier = Modifier,
    tagAds: String = "",
    priorityAds: Int = 0,
    layout: Int = R.layout.layout_ads_native_no_media_2
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            val adsView: TemplateViewMultiAds = LayoutInflater.from(context)
                .inflate(
                    layout,
                    null,
                    false
                ) as TemplateViewMultiAds

            adsView.apply {
                changePriority(priorityAds)
                setTagAds(tagAds)
                showAdsNative(
                    frameLayoutAds = adsView,
                    idAdmob = idAdmob,
                    idApplovin = idApplovin,
                    appCompatActivity
                )
            }
            adsView
        }
    )
}

@Composable
internal fun ViewAdsBanner(
    idAdmob: String,
    idApplovin: String,
    appCompatActivity: AppCompatActivity,
    modifier: Modifier = Modifier,
    tagAds: String = "",
    layout: Int = R.layout.layout_ads_banner
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            val adsView: AdsFrameLayout = LayoutInflater.from(context)
                .inflate(
                    layout,
                    null,
                    false
                ) as AdsFrameLayout

            adsView.apply {
                tag = tagAds
                showAdsBanner(adsView,
                    idAdmob,
                    idApplovin,
                    appCompatActivity)
            }
            adsView
        }
    )
}