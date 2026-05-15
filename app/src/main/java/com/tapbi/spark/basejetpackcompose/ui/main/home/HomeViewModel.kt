package com.tapbi.spark.basejetpackcompose.ui.main.home

import androidx.lifecycle.viewModelScope
import com.tapbi.spark.basejetpackcompose.data.model.ResultListPageTemplate
import com.tapbi.spark.basejetpackcompose.data.repository.ThemeRepository
import com.tapbi.spark.basejetpackcompose.navigation.MainNavigator
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import com.tapbi.spark.ui_common_sdk.components.ContentState
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

class HomeViewModel @Inject constructor(
    val repository: ThemeRepository,
    val onboardingNavigator: MainNavigator
) :
    BaseViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState.EMPTY)
    val uiState = _uiState.asStateFlow()

    fun fetchData() {
        viewModelScope.launch(Dispatchers.IO + CoroutineExceptionHandler { _, _ ->
            _uiState.update {
                it.copy(data = ResultListPageTemplate(ContentState.ERROR, listOf()))
            }
        }) {
            _uiState.update {
                it.copy(data = repository.getThemes())
            }
        }
    }

    fun showPremiumScreen() {
        onboardingNavigator.navigateTo(NavigationScreen.PremiumScreen.route)
    }

    init {
        Timber.e("HaiPd fetchData: ")
        fetchData()
    }
}