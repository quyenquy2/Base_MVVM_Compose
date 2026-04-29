package com.tapbi.spark.basejetpackcompose.manager

import android.content.Context
import androidx.startup.Initializer
import com.ironman.trueads.common.RemoteConfigControl.initRemoteConfig

class RemoteConfigInitializer : Initializer<Unit> {

    override fun create(context: Context) {
        try {
            initRemoteConfig(context, null)
        } catch (_: Exception) {
        }
    }

    override fun dependencies(): List<Class<out Initializer<*>>> {
        return emptyList()
    }
}