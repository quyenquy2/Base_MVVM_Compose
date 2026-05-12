package com.tapbi.spark.basejetpackcompose.ui.main.splash

import androidx.lifecycle.viewModelScope
import com.tapbi.spark.basejetpackcompose.navigation.MainNavigator
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import com.tapbi.spark.basejetpackcompose.ui.main.language.LanguageUiState
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils
import com.tapbi.spark.ui_common_sdk.components.ContentState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class SplashViewModel @Inject constructor(
    private val splashNavigator: MainNavigator,
) : BaseViewModel() {

    internal fun openLanguageFromSplash() {
        splashNavigator.openLanguageFromSplash()
    }
}
