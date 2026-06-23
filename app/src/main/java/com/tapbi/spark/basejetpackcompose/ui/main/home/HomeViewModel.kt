package com.tapbi.spark.basejetpackcompose.ui.main.home

import androidx.lifecycle.viewModelScope
import com.tapbi.spark.basejetpackcompose.data.model.ResultListPageTemplate
import com.tapbi.spark.basejetpackcompose.data.repository.ThemeRepository
import com.tapbi.spark.basejetpackcompose.navigation.MainNavigator
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import com.tapbi.spark.ui_common_sdk.components.ContentState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val repository: ThemeRepository,
    val navigation: MainNavigator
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
        navigation.navigateTo(NavigationScreen.PremiumScreen.route)
    }

    init {
        fetchData()
    }
}