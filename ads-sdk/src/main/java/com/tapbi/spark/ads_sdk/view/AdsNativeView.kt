package com.tapbi.spark.ads_sdk.view

import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.ads.nativetemplates.TemplateViewMultiAds
import com.tapbi.spark.ads_sdk.R
import com.tapbi.spark.ads_sdk.feature.showAdsNative

@Composable
fun ViewAdsNative(
    idAdmob: Int,
    idApplovin: Int,
    appCompatActivity: AppCompatActivity?,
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