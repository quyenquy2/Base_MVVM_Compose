package com.tapbi.spark.basejetpackcompose.ui.main.language

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.ironman.spark.billing.BillingManager
import com.tapbi.spark.ads_sdk.AdsConstant
import com.tapbi.spark.ads_sdk.feature.AdsUiState
import com.tapbi.spark.basejetpackcompose.common.models.Language
import com.tapbi.spark.ui_common_sdk.components.ContentState


data class LanguageUiState(
    val contentState: ContentState,
    val data: List<Language>,
    val selectedLocale: String = "",
    val isFromSplash: Boolean = true,
    val adsUiState: AdsUiState = AdsUiState(false, "")
) {
    companion object {
        val EMPTY =
            LanguageUiState(
                contentState = ContentState.LOADING,
                data = emptyList(),
                selectedLocale = ""
            )
    }
}
