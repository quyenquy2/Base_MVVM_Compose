package com.tapbi.spark.ads_sdk.feature

data class AdsUiState(val showAds: Boolean, val reloadKey: Int/*(For items in lazy columns)*/)