package com.tapbi.spark.basejetpackcompose.ui.base

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.ironman.spark.billing.BillingManager
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils
import com.tapbi.spark.basejetpackcompose.utils.ViewUtils

abstract class BaseActivity<VM : BaseViewModel> : AppCompatActivity() {
    lateinit var viewModel: VM
    var statusBarHeight = 0
    abstract fun getViewModel(): Class<VM>

    override fun onCreate(savedInstanceState: Bundle?) {
        LocaleUtils.applyLocale(this)
        super.onCreate(savedInstanceState)
        statusBarHeight = ViewUtils.getStatusBarHeight()
        viewModel = ViewModelProvider(this)[getViewModel()]
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        initBilling()
        setupView(savedInstanceState)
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

}