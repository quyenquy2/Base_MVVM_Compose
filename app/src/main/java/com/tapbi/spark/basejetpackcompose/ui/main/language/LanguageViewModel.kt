package com.tapbi.spark.basejetpackcompose.ui.main.language

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.tapbi.spark.basejetpackcompose.ui.base.BaseViewModel
import com.tapbi.spark.basejetpackcompose.utils.LocaleUtils
import com.tapbi.spark.ui_common_sdk.components.ContentState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel @Inject constructor() : BaseViewModel() {
    var uiState by mutableStateOf(LanguageUiState.EMPTY)
        private set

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
            uiState = uiState.copy(
                contentState = ContentState.LOADED,
                data = listLanguages,
                selectedLocale = selectedLocale
            )
        }
    }

    fun updateSelectedLocale(local: String, pos: Int) {
        uiState = uiState.copy(
            selectedLocale = local,
            data = uiState.data.copy(posLanguageSelected = pos)
        )
    }

}