package com.tapbi.spark.basejetpackcompose.ui.main.language

import com.ironman.spark.billing.BillingManager
import com.tapbi.spark.basejetpackcompose.common.models.ListLanguage
import com.tapbi.spark.ui_common_sdk.components.ContentState


data class LanguageUiState(
    val contentState: ContentState,
    val data: ListLanguage,
    val isPremium: Boolean = BillingManager.isPremium,
    val selectedLocale: String
) {
    companion object {
        val EMPTY =
            LanguageUiState(
                contentState = ContentState.LOADING,
                data = loadingData(),
                selectedLocale = ""
            )

        private fun loadingData() = ListLanguage(arrayListOf(), -1)
    }
}
