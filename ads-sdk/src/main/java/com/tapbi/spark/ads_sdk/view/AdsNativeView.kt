package com.tapbi.spark.ads_sdk.view

import android.R.attr.type
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.ads.nativetemplates.TemplateViewMultiAds

@Composable
fun NativeAdsView(
    modifier: Modifier = Modifier,
    tagAds: String = "",
    priorityAds: Int = 0
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            TemplateViewMultiAds(context).apply {
                tag = tagAds
                minimumHeight = 60.dp.value.toInt()
                type
                changePriority(priorityAds)
            }
        }
    )
}