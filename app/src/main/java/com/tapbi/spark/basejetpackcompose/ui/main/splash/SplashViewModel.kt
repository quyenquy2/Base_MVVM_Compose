package com.tapbi.spark.basejetpackcompose.ui.main.splash

import androidx.lifecycle.viewModelScope
import com.ironman.spark.billing.BillingManager
import com.tapbi.spark.basejetpackcompose.navigation.MainNavigator
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class SplashViewModel @Inject constructor(
    private val splashNavigator: MainNavigator,
) : BaseViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState.EMPTY)
    val uiState = _uiState.asStateFlow()


    internal fun nextScreen() {
        if (uiState.value.nextScreen) {
            openLanguageFromSplash()
            _uiState.update { it.copy(nextScreen = false) }
        }
    }

    internal fun openLanguageFromSplash() {
        splashNavigator.navigateTo(NavigationScreen.HomeScreen.route)
    }

    internal fun initConsent(isPremium: Boolean) {
        if (initConsentStarted()) return
        updateInitConsentStarted()
        viewModelScope.launch {
            delay(3000)
            if (isPremium) {
                _uiState.update { it.copy(nextScreen = true, isPremium = true) }
            } else {
                _uiState.update { it.copy(adInitRequestId = it.adInitRequestId + 1) }
            }
        }
    }

    internal fun onSplashAdFlowReadyToContinue() {
        _uiState.update { it.copy(nextScreen = true) }
    }

    private fun initConsentStarted() = _uiState.value.initConsentStarted

    private fun updateInitConsentStarted() {
        _uiState.update { it.copy(initConsentStarted = true) }
    }


    init {
        BillingManager.refreshPurchase(
            needShowMessage = false, forceRefresh = false, onBillingListener = null
        )
    }

}
