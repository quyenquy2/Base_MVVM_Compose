package com.tapbi.spark.basejetpackcompose.ui.base

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.ironman.spark.billing.BillingManager
import com.ironman.spark.billing.PremiumLiveData
import com.ironman.trueads.multiads.MultiAdsControl
import com.tapbi.spark.basejetpackcompose.App
import com.tapbi.spark.basejetpackcompose.common.Constant
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils

abstract class BaseActivity<VM : BaseViewModel> : AppCompatActivity() {
    lateinit var viewModel: VM
    var isPro = false
    abstract fun getViewModel(): Class<VM>
    abstract fun setupData()
    override fun onCreate(savedInstanceState: Bundle?) {
        LocaleUtils.applyLocale(this)
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[getViewModel()]
        initBilling()
        PremiumLiveData.get().observe(this) { aBoolean ->
            if (aBoolean != null) {
                if (isPro != aBoolean) {
                    isPro = aBoolean
                    updateWhenBecomePro(aBoolean)
                }
            }
        }
        isPro = if (PremiumLiveData.get().value == null) App.instance.mPrefHelper.getBoolean(
            Constant.IS_PRO, false
        ) else PremiumLiveData.get().value!!
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setupView(savedInstanceState)
        setupData()
    }

    override fun attachBaseContext(newBase: Context) {
        LocaleUtils.applyLocale(newBase)
        super.attachBaseContext(newBase)
    }

    abstract fun setupView(savedInstanceState: Bundle?)

    private fun initBilling() {
        BillingManager.hasPlayStore(this)
        BillingManager.setupBillingClient()
        lifecycle.addObserver(BillingManager)
    }

    open fun updateWhenBecomePro(isPro: Boolean) {
    }

    open fun enableShowOpenForeground(enable: Boolean) {
        MultiAdsControl.enableShowAdsOpenForeground(App.instance, enable)
    }

}