package com.tapbi.spark.basejetpackcompose.ui.main.home

import androidx.lifecycle.viewModelScope
import com.tapbi.spark.basejetpackcompose.common.models.LoadDataState
import com.tapbi.spark.basejetpackcompose.data.model.ResultListPageTemplate
import com.tapbi.spark.basejetpackcompose.data.repository.ThemeRepository
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(val repository: ThemeRepository) :
    BaseViewModel() {
    val stateLoadData = MutableStateFlow(ResultListPageTemplate(LoadDataState.LOADING, listOf()))

    fun getData() {
        viewModelScope.launch(Dispatchers.IO + CoroutineExceptionHandler { _, e ->
            stateLoadData.value = ResultListPageTemplate(LoadDataState.ERROR, listOf())
        }) {
            stateLoadData.value = repository.getThemes()
        }
    }
}