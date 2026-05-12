package com.tapbi.spark.ads_sdk

import android.app.Activity
import android.app.Application
import android.content.Context
import com.ironman.spark.billing.BillingManager
import com.ironman.trueads.admob.ControlAds.createDebugSetting
import com.ironman.trueads.admob.ControlAds.delayShowTime
import com.ironman.trueads.admob.ControlAds.setupUnitIdAdmobWaterFall
import com.ironman.trueads.admob.nativead.NativeAdAdmob.checkToRefreshAds
import com.ironman.trueads.applovin.ControlAdsMAX
import com.ironman.trueads.common.Common.getListHashDeviceTapbi
import com.ironman.trueads.common.RemoteConfigControl.initRemoteConfig
import com.ironman.trueads.multiads.InitMultiAdsListener
import com.ironman.trueads.multiads.MultiAdsControl

fun initAds(activity: Activity, listener: InitMultiAdsListener?, application: Application) {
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
        application.getString(R.string.ironsource_app),
        true,
        listener
    )
}

fun loadAdsManual(applicationContext: Application) {
    if (BillingManager.isPremium) return
    checkToRefreshAds()
    MultiAdsControl.loadAdsInterstitialManual(applicationContext)
    MultiAdsControl.loadAdsRewardManual(applicationContext)
    checkToRefreshAds()
}

fun initRemoteConfig(context: Context){
    initRemoteConfig(context, null)
}
