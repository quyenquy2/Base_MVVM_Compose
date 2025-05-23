package com.tapbi.spark.basejetpackcompose

import android.app.Activity
import android.content.res.Configuration
import android.preference.PreferenceManager
import androidx.multidex.BuildConfig
import androidx.multidex.MultiDexApplication
import com.tapbi.spark.basejetpackcompose.common.Constant
import com.tapbi.spark.basejetpackcompose.data.local.SharedPreferenceHelper
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils
import com.tapbi.spark.basejetpackcompose.utils.MyDebugTree
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import java.util.Locale
import javax.inject.Inject

@HiltAndroidApp
class App : MultiDexApplication() {
    @Inject
    lateinit var mPrefHelper: SharedPreferenceHelper

    override fun onCreate() {
        super.onCreate()
        instance = this
        initLog()
        initLanguage()
    }

    private fun initLanguage() {
        val preferences = PreferenceManager
            .getDefaultSharedPreferences(baseContext)
        var newUsing = preferences.getInt(Constant.NEW_USING, 0)
        if (newUsing == 0) {
            newUsing = 1
            preferences.edit().putInt(Constant.NEW_USING, newUsing).apply()
            for (i in LocaleUtils.getLanguages(baseContext).indices) {
                val newLocale = Locale(LocaleUtils.getLanguages(baseContext)[i].codeLocale)
                if (newLocale.language.contains(LocaleUtils.getLocaleCompat(baseContext.resources).language)) {
                    preferences.edit().putString(
                        Constant.PREF_SETTING_LANGUAGE, LocaleUtils.getLanguages(
                            baseContext
                        )[i].codeLocale
                    ).apply()
                    break
                }
            }
        }
    }


    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        LocaleUtils.applyLocale(this)
    }

    private fun initLog() {
        if (BuildConfig.DEBUG) {
            Timber.plant(MyDebugTree())
        }
    }

    companion object {
        @JvmStatic
        lateinit var instance: App
    }
}