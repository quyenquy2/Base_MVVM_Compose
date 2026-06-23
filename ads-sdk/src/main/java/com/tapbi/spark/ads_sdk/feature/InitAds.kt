package com.tapbi.spark.ads_sdk.feature

import android.app.Activity
import android.app.Application
import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import com.ironman.spark.billing.BillingManager
import com.ironman.spark.billing.PremiumLiveData
import com.ironman.trueads.admob.ControlAds.createDebugSetting
import com.ironman.trueads.admob.ControlAds.delayShowTime
import com.ironman.trueads.admob.ControlAds.enableAutoRefresh
import com.ironman.trueads.admob.ControlAds.setupUnitIdAdmobWaterFall
import com.ironman.trueads.admob.nativead.NativeAdAdmob.checkToRefreshAds
import com.ironman.trueads.applovin.ControlAdsMAX
import com.ironman.trueads.common.Common.getListHashDeviceTapbi
import com.ironman.trueads.common.RemoteConfigControl.initRemoteConfig
import com.ironman.trueads.multiads.InitMultiAdsListener
import com.ironman.trueads.multiads.MultiAdsControl
import com.tapbi.spark.ads_sdk.BuildConfig
import com.tapbi.spark.ads_sdk.R
import timber.log.Timber

private fun initAds(activity: Activity, listener: InitMultiAdsListener?, application: Application) {
    delayShowTime = 600L
    createDebugSetting(
        activity.applicationContext,
        BuildConfig.DEBUG,
        true,
        getListHashDeviceTapbi(application)
    )
    setupUnitIdAdmobWaterFall(
        application,
        application.resources.getStringArray(R.array.admob_id_open_app),
        application.resources.getStringArray(R.array.admob_full_id),
        application.resources.getStringArray(R.array.admob_video_reward_id),
        application.resources.getStringArray(R.array.admob_native_id_interstitial)
    )
    ControlAdsMAX.setupAds(
        application,
        application.resources.getStringArray(R.array.applovin_id_ads_open),
        application.resources.getStringArray(R.array.applovin_id_ads_interstitial),
        application.resources.getStringArray(R.array.applovin_id_ads_reward),
        application.resources.getStringArray(R.array.applovin_id_native_interstitial)
    )
    MultiAdsControl.initAdsWithConsent(
        activity,
        BuildConfig.DEBUG,
        application.getString(R.string.applovin_sdk_key),
        true,
        listener
    )
}

internal fun initAdAndLoadAds(
    appCompatActivity: AppCompatActivity,
    application: Application,
    nextScreen: (() -> Unit)? = null,
    loadAdsOpen: (() -> Unit)? = null
) {
    Timber.e("HaiPd initAdAndLoadAds: ")
    initAds(appCompatActivity, object : InitMultiAdsListener {
        override fun onInitAllAdsCompleted(
            networkAdsStateAll: Long,
            canNextScreen: Boolean,
        ) {
            autoLoadsAds(appCompatActivity)
            if (canNextScreen) {
                nextScreen?.invoke()
            }
        }

        override fun onLoadAdsOpen(networkAdsOpen: String?) {
            enableAutoRefresh = true
            loadAdsOpen?.invoke()
            loadAdsManual(application)
        }
    }, application)
}


fun loadAdsManual(applicationContext: Application) {
    if (BillingManager.isPremium) return
    checkToRefreshAds()
    MultiAdsControl.loadAdsInterstitialManual(applicationContext)
    MultiAdsControl.loadAdsRewardManual(applicationContext)
    checkToRefreshAds()
}

fun initRemoteConfig(context: Context) {
    initRemoteConfig(context, null)
}

fun enableAutoRefresh(value: Boolean) {
    enableAutoRefresh = value
}

fun enableShowOpenForeground(enable: Boolean, context: Application) {
    MultiAdsControl.enableShowAdsOpenForeground(context, enable)
}

fun loadAdsForShowLater(activity: Activity, context: Application) {
    MultiAdsControl.enableShowAdsOpenForeground(context, true)
    MultiAdsControl.loadAdsForShowLater(activity)
}

fun initWaitingBillingAndRemoteConfig(
    activity: AppCompatActivity, application: Application, nextScreen: (() -> Unit)? = null,
    loadAdsOpen: (() -> Unit)? = null,
) {
    MultiAdsControl.waitBillingAndRemoteConfigReady(
        activity,
        PremiumLiveData.get()
    ) { status ->
        if (!status.isPremium) {
            initAdAndLoadAds(
                appCompatActivity = activity,
                application = application,
                nextScreen = nextScreen,
                loadAdsOpen = loadAdsOpen,
            )
        } else {
            nextScreen?.invoke()
        }
    }
}


