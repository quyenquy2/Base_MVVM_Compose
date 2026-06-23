package com.tapbi.spark.basejetpackcompose

import androidx.multidex.MultiDexApplication
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.tapbi.spark.ads_sdk.feature.BillingAppManager
import com.tapbi.spark.basejetpackcompose.utils.MyDebugTree
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class App : MultiDexApplication() {


    override fun onCreate() {
        super.onCreate()
        instance = this
        false.enableFirebaseCrashlytics()
        initLog()
        BillingAppManager.initResource(this)
    }

    private fun Boolean.enableFirebaseCrashlytics() {
        FirebaseCrashlytics.getInstance().isCrashlyticsCollectionEnabled = this
    }

    private fun initLog() {
        if (BuildConfig.DEBUG) {
            Timber.plant(MyDebugTree())
        }
    }

    companion object {
        lateinit var instance: App
    }
}