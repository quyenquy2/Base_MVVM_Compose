package com.tapbi.spark.ads_sdk.screen

import androidx.appcompat.app.AppCompatActivity
import com.tapbi.spark.ads_sdk.R
import com.tapbi.spark.ads_sdk.feature.showAdsFull
import com.tapbi.spark.ads_sdk.feature.showAdsReward

fun showAdsInterFinishOnboard(
    isPremium: Boolean,
    appCompatActivity: AppCompatActivity?,
    nextAfterFullScreen: (() -> Unit)
) {
    showAdsFull(
        appCompatActivity?.getString(R.string.tag_inter_finish_onboard)?:"",
        appCompatActivity,
        isPremium,
        nextAfterFullScreen
    )
}

fun showAdsRewardFinishOnboard(
    isPremium: Boolean, appCompatActivity: AppCompatActivity?,
    onComplete: () -> Unit,
    onFail: () -> Unit = {}
) {
    if (isPremium || appCompatActivity == null) {
        onComplete.invoke()
        return
    }
    showAdsReward(
        appCompatActivity.getString(R.string.tag_reward_finish_onboard),
        appCompatActivity, onComplete, onFail
    )
}
