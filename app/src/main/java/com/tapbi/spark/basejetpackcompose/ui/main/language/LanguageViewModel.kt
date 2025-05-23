package com.tapbi.spark.basejetpackcompose.ui.main.language

import androidx.lifecycle.viewModelScope
import com.tapbi.spark.basejetpackcompose.common.models.ListLanguage
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel @Inject constructor() : BaseViewModel() {
    val listLanguage = MutableStateFlow<ListLanguage>(ListLanguage(arrayListOf(), -1))
    fun getLanguages() {
        viewModelScope.launch(Dispatchers.IO + CoroutineExceptionHandler { _, _ ->
            listLanguage.value = ListLanguage(arrayListOf(), -1)
        }) {
            listLanguage.value = LocaleUtils.getListLanguage()
        }
    }
}