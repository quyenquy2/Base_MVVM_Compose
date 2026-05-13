package com.tapbi.spark.basejetpackcompose.ui.main.splash

import com.tapbi.spark.basejetpackcompose.navigation.utils.MainNavigator
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import javax.inject.Inject

class SplashViewModel @Inject constructor(
    private val splashNavigator: MainNavigator,
) : BaseViewModel() {

    internal fun openLanguageFromSplash() {
        splashNavigator.openLanguageFromSplash()
    }
}
