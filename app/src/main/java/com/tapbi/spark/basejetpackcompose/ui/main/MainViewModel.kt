package com.tapbi.spark.basejetpackcompose.ui.main

import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : BaseViewModel() {
    private val _uiState = MutableStateFlow(MainUiState.EMPTY)
    val uiState = _uiState.asStateFlow()
    fun updatePremium(value: Boolean) {
        _uiState.update { it.copy(isPro = value) }
    }

    fun updateWhenPurchased(value: Boolean) {
        _uiState.update { it.copy(onPurchased = value) }
    }
}