package com.tapbi.spark.ads_sdk.feature

import androidx.appcompat.app.AppCompatActivity
import com.applovin.mediation.MaxAd
import com.applovin.mediation.MaxReward
import com.ironman.trueads.multiads.InterstitialAdsListener
import com.ironman.trueads.multiads.MultiAdsControl
import com.ironman.trueads.multiads.RewardAdsListener
import com.ironman.trueads.multiads.ShowOpenAdsListener
import timber.log.Timber

fun showAdsOpen(appCompatActivity: AppCompatActivity, nextAfterAds: () -> Unit) {
    MultiAdsControl.setConfigForAdsOpenSplash(appCompatActivity)
    MultiAdsControl.loadAndShowOpenAds(
        appCompatActivity,
        true,
        object : ShowOpenAdsListener {
            override fun onPrepareShowAdsOpenApp() {
            }

            override fun onLoadedAdsOpenApp() {
            }

            override fun onLoadFailAdsOpenApp() {
                nextAfterAds()
            }

            override fun onShowAdsOpenAppDismissed() {
                nextAfterAds()
            }

            override fun onAdsOpenLoadedButNotShow() {
                nextAfterAds()
            }

            override fun onAdsOpenClicked() {
            }

            override fun onAdRevenuePaid(ad: MaxAd?) {

            }
        })
}

fun showAdsFull(
    positionAdsName: String,
    appCompatActivity: AppCompatActivity?,
    isPro: Boolean,
    nextAfterFullScreen: (() -> Unit)
) {
    nextAfterFullScreen.invoke()
    if (!isPro && appCompatActivity != null) {
        showAdsFullWaiting(positionAdsName, appCompatActivity)
    }
}

fun showAdsFullWaiting(
    positionAdsName: String,
    appCompatActivity: AppCompatActivity,
    manualMode: Boolean = false,
    waitingShow: Boolean = false,
    nextAfterFullScreen: (() -> Unit)? = null,
    nextAfterShowFail: (() -> Unit)? = null
) {
    Timber.e("HaiPd showAdsFull: $positionAdsName")
    MultiAdsControl.showInterstitial(
        appCompatActivity,
        positionAdsName,
        manualMode,
        waitingShow,
        showInterstitialAdsListener = object : InterstitialAdsListener {
            override fun onAdRevenuePaid(ad: MaxAd) {
            }

            override fun onInterstitialAdsClicked(adsType: Int) {

            }

            override fun onInterstitialAdsClose(adsType: Int) {
                nextAfterFullScreen?.invoke()
            }

            override fun onInterstitialAdsLoadFailed(adsType: Int) {

            }

            override fun onInterstitialAdsLoaded(adsType: Int) {

            }

            override fun onInterstitialAdsNotShow(adsType: Int) {
                nextAfterShowFail?.invoke() ?: run { nextAfterFullScreen?.invoke() }
            }

            override fun onInterstitialAdsShowFailed(adsType: Int) {
                nextAfterShowFail?.invoke() ?: run { nextAfterFullScreen?.invoke() }
            }

            override fun onInterstitialAdsShowFully(adsType: Int) {

            }

            override fun onPrepareShowInterstitialAds(adsType: Int) {
            }
        })
}

fun showAdsReward(
    tag: String,
    appCompatActivity: AppCompatActivity,
    onComplete: () -> Unit,
    onFail: () -> Unit = {}
) {
    Timber.e("HaiPd showAdsReward: $tag")

    var rewarded = false
    var closed = false
    var handled = false

    fun completeIfNeeded() {
        if (rewarded && closed && !handled) {
            handled = true
            onComplete()
        }
    }

    MultiAdsControl.showReward(
        appCompatActivity,
        tag,
        object : RewardAdsListener {

            override fun onAdsRewarded(
                adsType: Int,
                maxReward: MaxReward?,
                rewardItem: Int
            ) {
                rewarded = true
                completeIfNeeded()
            }

            override fun onRewardAdsClose(adsType: Int) {
                closed = true
                completeIfNeeded()
            }

            override fun onRewardAdsShowFailed(adsType: Int) {
                if (!handled) {
                    handled = true
                    onFail()
                }
            }

            override fun onAdRevenuePaid(ad: MaxAd) {}

            override fun onPrepareShowRewardAds(adsType: Int) {}

            override fun onRewardAdsClicked(adsType: Int) {}
        }
    )
}
