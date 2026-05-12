package com.tapbi.spark.basejetpackcompose

import android.content.res.Configuration
import androidx.multidex.MultiDexApplication
import com.ironman.spark.billing.BillingManager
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
        BillingManager.init(
            this,
            null,
            listOf( getString(R.string.purchase_pro_id_permanently)),
            listOf(*resources.getStringArray(R.array.subscription_list)),
            "REMOVE_ADS"
        )
    }

    private fun initLanguage() {
        var newUsing = mPrefHelper.getInt(Constant.NEW_USING, 0)
        if (newUsing == 0) {
            newUsing = 1
            mPrefHelper.putInt(Constant.NEW_USING, newUsing)
            val list = LocaleUtils.getLanguages(this)
            for (i in list.indices) {
                val newLocale = Locale(list[i].codeLocale)
                if (newLocale.language.contains(LocaleUtils.getLocaleCompat(baseContext.resources).language)) {
                    mPrefHelper.putString(
                        Constant.PREF_SETTING_LANGUAGE, list[i].codeLocale
                    )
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