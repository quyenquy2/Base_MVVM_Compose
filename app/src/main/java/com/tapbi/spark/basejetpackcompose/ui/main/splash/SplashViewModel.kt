package com.tapbi.spark.basejetpackcompose.ui.main.splash

import androidx.lifecycle.viewModelScope
import com.ironman.spark.billing.BillingManager
import com.tapbi.spark.ads_sdk.showAdsOpen
import com.tapbi.spark.basejetpackcompose.extension.initAdAndLoadAds
import com.tapbi.spark.basejetpackcompose.navigation.MainNavigator
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import com.tapbi.spark.basejetpackcompose.ui.main.MainActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

class SplashViewModel @Inject constructor(
    private val splashNavigator: MainNavigator,
) : BaseViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState.EMPTY)
    val uiState = _uiState.asStateFlow()


    internal fun nextScreen() {
        if (uiState.value.nextScreen) {
            Timber.e("HaiPd nextScreen: ")
            openLanguageFromSplash()
            _uiState.update { it.copy(nextScreen = false) }
        }
    }

    internal fun openLanguageFromSplash() {
        splashNavigator.openLanguageFromSplash()
    }

    internal fun initConsent(isPremium: Boolean, activity: MainActivity?) {
        Timber.e("HaiPd initConsent: ")
        viewModelScope.launch {
            if (isPremium) {
                _uiState.update { it.copy(nextScreen = true, isPremium = true) }
            } else {
                delay(3000)
                activity?.initAdAndLoadAds(nextScreen = {
                    _uiState.update { it.copy(nextScreen = true) }
                }, loadAdsOpen = {
                    showAdsOpen(activity)
                })
            }
        }
    }

    internal fun showAdsOpen(activity: MainActivity) {
        Timber.e("HaiPd showAdsOpen: ")
        showAdsOpen(activity) {
            _uiState.update { it.copy(nextScreen = true) }
        }
    }

    init {
        BillingManager.refreshPurchase(
            needShowMessage = false, forceRefresh = false, onBillingListener = null
        )
    }

}
