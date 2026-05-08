package com.tapbi.spark.basejetpackcompose.ui.main.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.tapbi.spark.basejetpackcompose.data.model.ResultListPageTemplate
import com.tapbi.spark.basejetpackcompose.data.repository.ThemeRepository
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import com.tapbi.spark.ui_common_sdk.components.ContentState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(val repository: ThemeRepository) :
    BaseViewModel() {
    var uiState by mutableStateOf(HomeUiState.EMPTY)
        private set

    fun fetchData() {
        viewModelScope.launch(Dispatchers.IO + CoroutineExceptionHandler { _, _ ->
            uiState = uiState.copy(data = ResultListPageTemplate(ContentState.ERROR, listOf()))
        }) {
            uiState = uiState.copy(data = repository.getThemes())
        }
    }
}