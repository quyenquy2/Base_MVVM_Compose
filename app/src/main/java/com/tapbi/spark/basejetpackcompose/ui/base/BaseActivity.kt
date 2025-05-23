package com.tapbi.spark.basejetpackcompose.ui.base

import android.content.Context
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.lifecycle.ViewModelProvider
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils
import com.tapbi.spark.basejetpackcompose.utils.ViewUtils

abstract class BaseActivity<VM : BaseViewModel> : BaseHiltActivity() {
    lateinit var viewModel: VM
    var statusBarHeight = 0
    abstract fun getViewModel(): Class<VM>

    override fun onCreate(savedInstanceState: Bundle?) {
        LocaleUtils.applyLocale(this)
        super.onCreate(savedInstanceState)
        statusBarHeight = ViewUtils.getStatusBarHeight()
        viewModel = ViewModelProvider(this)[getViewModel()]
        changeSystemUIColorFullScreen(
            Color.TRANSPARENT,
            Color.TRANSPARENT,
            darkNavigation = true,
            darkStatusBar = true,
            fullScreen = false
        )
        setupView(savedInstanceState)
    }

    override fun attachBaseContext(newBase: Context) {
        LocaleUtils.applyLocale(newBase)
        super.attachBaseContext(newBase)
    }

    abstract fun setupView(savedInstanceState: Bundle?)

    fun changeSystemUIColorFullScreen(
        colorStatusBar: Int,
        colorNavigationBar: Int,
        darkStatusBar: Boolean,
        darkNavigation: Boolean,
        fullScreen: Boolean
    ) {
        val systemUiScrim = Color.parseColor("#40000000")
        var systemUiVisibility = 0
        val winParams = window.attributes
        if (!darkStatusBar) {
            systemUiVisibility = systemUiVisibility or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
        window.statusBarColor = colorStatusBar
        if (darkNavigation) {
            window.navigationBarColor = colorNavigationBar
        } else {
            window.navigationBarColor = systemUiScrim
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (!darkNavigation) {
                systemUiVisibility = systemUiVisibility or View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
            }
            window.navigationBarColor = colorNavigationBar
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                try {
                    window.isNavigationBarContrastEnforced = false
                } catch (ignored: NoSuchMethodError) {
                }
            }
        }

        systemUiVisibility = if (!fullScreen) {
            systemUiVisibility or
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        } else {
            systemUiVisibility or
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
                    View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION or
                    View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        }
        window.decorView.systemUiVisibility = systemUiVisibility
        window.attributes = winParams
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
    }
}