package com.tapbi.spark.basejetpackcompose.manager

import android.content.Context
import androidx.startup.Initializer
import com.tapbi.spark.ads_sdk.feature.initRemoteConfig

class RemoteConfigInitializer : Initializer<Unit> {

    override fun create(context: Context) {
        try {
            initRemoteConfig(context)
        } catch (_: Exception) {
        }
    }

    override fun dependencies(): List<Class<out Initializer<*>>> {
        return emptyList()
    }
}