package com.tapbi.spark.basejetpackcompose.ui.main.splash

import android.app.Activity
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.ironman.spark.billing.BillingManager
import com.tapbi.spark.ads_sdk.AdsConstant
import com.tapbi.spark.ads_sdk.R
import com.tapbi.spark.ads_sdk.feature.showAdsFullWaiting
import com.tapbi.spark.ads_sdk.feature.showAdsOpen
import com.tapbi.spark.basejetpackcompose.extension.initAdsAndLoadAds
import com.tapbi.spark.basejetpackcompose.navigation.MainNavigator
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import com.tapbi.spark.basejetpackcompose.ui.main.MainActivity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val navigation: MainNavigator,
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
        navigation.navigateTo(NavigationScreen.LanguageScreen.route)
    }

    internal fun initConsent(activity: Activity?) {
        val mainActivity = activity as? MainActivity
        mainActivity ?: return

        if (mainActivity.isFinishing || mainActivity.isDestroyed) {
            return
        }

        mainActivity.initAdsAndLoadAds(
            nextScreen = {
                _uiState.update { it.copy(nextScreen = true) }
            },
            loadAdsOpen = {
                if (!mainActivity.isFinishing && !mainActivity.isDestroyed) {
                    showAds(mainActivity)
                }
            },
        )
    }

    fun showAds(activity: AppCompatActivity) {
        val typeAdsOpen = FirebaseRemoteConfig.getInstance().getLong(AdsConstant.TYPE_ADS_SPLASH)
        if (typeAdsOpen == 0L) {
            showAdsOpen(
                appCompatActivity = activity,
                nextAfterAds = {
                    onSplashAdFlowReadyToContinue()
                }
            )
        } else {
            showAdsFullWaiting(
                positionAdsName = activity.getString(R.string.tag_inter_open),
                appCompatActivity = activity,
                manualMode = true,
                waitingShow = true,
                nextAfterFullScreen = {
                    onSplashAdFlowReadyToContinue()
                },
                nextAfterShowFail = {
                    showAdsOpen(
                        appCompatActivity = activity,
                        nextAfterAds = {
                            onSplashAdFlowReadyToContinue()
                        }
                    )
                }
            )
        }
    }

    internal fun onSplashAdFlowReadyToContinue() {
        _uiState.update { it.copy(nextScreen = true) }
    }

    init {
        BillingManager.refreshPurchase(
            needShowMessage = false, forceRefresh = false, onBillingListener = null
        )
    }

}
