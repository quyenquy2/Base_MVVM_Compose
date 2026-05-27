package com.tapbi.spark.basejetpackcompose.ui.main.language

import android.app.Activity
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ironman.spark.billing.BillingManager.isPremium
import com.tapbi.spark.ads_sdk.feature.AdsUiState
import com.tapbi.spark.basejetpackcompose.navigation.MainNavigator
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils
import com.tapbi.spark.ui_common_sdk.components.ContentState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class LanguageViewModel @Inject constructor(
    private val onboardingNavigator: MainNavigator,
) : BaseViewModel() {
    private val _uiState = MutableStateFlow(LanguageUiState.EMPTY)
    val uiState = _uiState.asStateFlow()

    init {
        fetchData()
    }

    fun fetchData() {
        viewModelScope.launch(Dispatchers.IO) {
            var selectedLocale = ""
            val listLanguages = LocaleUtils.getListLanguage()
            if (listLanguages.list.isNotEmpty()) {
                val initialPos = listLanguages.posLanguageSelected
                if (initialPos in listLanguages.list.indices) {
                    selectedLocale = listLanguages.list[initialPos].codeLocale
                }
            }
            _uiState.update {
                it.copy(
                    contentState = ContentState.LOADED,
                    data = listLanguages,
                    selectedLocale = selectedLocale
                )
            }
        }
    }

    fun updateSelectedLocale(local: String, pos: Int) {
        _uiState.update {
            it.copy(
                selectedLocale = local,
                data = it.data.copy(posLanguageSelected = pos)
            )
        }
    }

    internal fun navigateToOnboarding() {
        onboardingNavigator.openOnboardingFromLanguage()
    }

    internal fun finishApp() {
        onboardingNavigator.finishApp()
    }

    internal fun applyLanguage(activity: Activity?){
        if (uiState.value.selectedLocale.isNotEmpty()) {
            activity?.let {
                LocaleUtils.applyLocalInFirst(it, uiState.value.selectedLocale)
                navigateToOnboarding()
            }
        }
    }

    internal fun updatePremium(isPremium: Boolean) {
        _uiState.update { it.copy(isPremium = isPremium) }
    }

    internal fun closeAdsFull(){
        _uiState.update { it.copy(adsUiState = AdsUiState(false,0)) }
    }

}
