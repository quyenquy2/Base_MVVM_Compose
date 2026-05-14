package com.tapbi.spark.ads_sdk.feature

import android.view.View
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import com.applovin.mediation.MaxAd
import com.applovin.mediation.MaxReward
import com.google.android.ads.nativetemplates.OnDecorationAds
import com.google.android.ads.nativetemplates.TemplateViewMultiAds
import com.ironman.spark.billing.BillingManager
import com.ironman.trueads.common.Common
import com.ironman.trueads.multiads.InterstitialAdsListener
import com.ironman.trueads.multiads.MultiAdsControl
import com.ironman.trueads.multiads.RewardAdsListener
import com.ironman.trueads.multiads.ShowBannerAdsListener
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
    appCompatActivity: AppCompatActivity,
    manualMode: Boolean = false,
    waitingShow: Boolean = false,
    nextAfterFullScreen: (() -> Unit)? = null,
    nextAfterShowFail: (() -> Unit)? = null
) {
    Timber.e("HaiPd showAdsFull: $positionAdsName")
    if (!BillingManager.isPremium) {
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
}


fun showAdsNative(
    frameLayoutAds: TemplateViewMultiAds,
    idAdmob: Int,
    idApplovin: Int,
    appCompatActivity: AppCompatActivity?,
    isMedia: Boolean = true,
    custom: Boolean = true,
    customNative: ((String?) -> Unit)? = null
) {
    if (BillingManager.isPremium || appCompatActivity == null) {
        frameLayoutAds.visibility = View.GONE
        return
    }
    frameLayoutAds.visibility = View.VISIBLE
    val hashMapNative = Common.getMapIdAdmobApplovin(
        appCompatActivity, idAdmob, idApplovin
    )
    MultiAdsControl.showNativeAd(
        appCompatActivity,
        hashMapNative,
        frameLayoutAds,
        isMedia,
        null,
        null,
        object : OnDecorationAds {
            override fun onDecoration(network: String?) {
                if (custom) {
                    customNative?.invoke(network)
                }
            }

        })
}

fun showAdsReward(
    name: String,
    appCompatActivity: AppCompatActivity,
    closeReward: () -> Unit,
    nextAfterReward: () -> Unit,
    onRewardShowFail: () -> Unit
) {
    MultiAdsControl.showReward(
        appCompatActivity, name, object : RewardAdsListener {
            override fun onRewardAdsShowFailed(adsType: Int) {
                onRewardShowFail()
            }

            override fun onRewardAdsClose(adsType: Int) {
                closeReward()
            }

            override fun onAdRevenuePaid(ad: MaxAd) {
            }

            override fun onAdsRewarded(adsType: Int, maxReward: MaxReward?, rewardItem: Int) {
                nextAfterReward()
            }

            override fun onPrepareShowRewardAds(adsType: Int) {
            }

            override fun onRewardAdsClicked(adsType: Int) {
            }
        })
}


fun showAdsBanner(
    bannerContainer: FrameLayout,
    unitIdAdmob: String,
    unitIdApplovin: String,
    appCompatActivity: AppCompatActivity?,
    checkCollapsibleBanner: Boolean = Common.enableAdsBannerCollapsible()
) {
    if (BillingManager.isPremium || appCompatActivity == null) {
        runCatching {
            bannerContainer.visibility = View.GONE
            MultiAdsControl.releaseBanner()
        }
        return
    }
    bannerContainer.visibility = View.VISIBLE
    val hashMapBanner = HashMap<String, String>()
    hashMapBanner[Common.ADS_NET_WORK_ADMOB] = unitIdAdmob
    hashMapBanner[Common.ADS_NET_WORK_APPLOVIN] = unitIdApplovin
    MultiAdsControl.setupAdsBanner(
        appCompatActivity,
        bannerContainer,
        hashMapBanner,
        null,
        false,
        checkCollapsibleBanner,
        object : ShowBannerAdsListener {
            override fun onPrepareShowBannerAds(adsType: Int) {
            }

            override fun onLoadFailBannerAds(adsType: Int) {
            }

            override fun onLoadedBannerAds(adsType: Int) {
            }

            override fun onBannerAdsAppClose(adsType: Int) {
            }

            override fun onBannerAdsNotShow(adsType: Int) {
            }

            override fun onBannerAdsClicked(adsType: Int) {
            }

            override fun onAdRevenuePaid(
                adsType: Int,
                ad: MaxAd?
            ) {

            }

        }
    )
}
