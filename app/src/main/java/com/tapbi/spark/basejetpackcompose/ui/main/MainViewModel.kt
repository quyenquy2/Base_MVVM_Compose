package com.tapbi.spark.basejetpackcompose.ui.main

import androidx.lifecycle.ViewModel
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : BaseViewModel() {
    private val _isPro = MutableStateFlow(false)
    val isPro = _isPro.asStateFlow()
    fun updatePremium(value: Boolean) {
        _isPro.value = value
    }
}