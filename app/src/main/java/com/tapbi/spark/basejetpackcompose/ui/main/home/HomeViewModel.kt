package com.tapbi.spark.basejetpackcompose.ui.main.home

import androidx.lifecycle.viewModelScope
import com.tapbi.spark.basejetpackcompose.common.models.StateLoadData
import com.tapbi.spark.basejetpackcompose.repository.CallScreenRepository
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(val callScreenRepository: CallScreenRepository) :
    BaseViewModel() {
    val stateLoadData = MutableStateFlow<StateLoadData>(StateLoadData.Loading())

    fun getData() {
        viewModelScope.launch(Dispatchers.IO + CoroutineExceptionHandler { _, e ->
            stateLoadData.value = StateLoadData.Error()
        }) {
            stateLoadData.value = StateLoadData.Finish().apply {
                this.category = callScreenRepository.loadCategoryTheme()
            }
        }
    }
}