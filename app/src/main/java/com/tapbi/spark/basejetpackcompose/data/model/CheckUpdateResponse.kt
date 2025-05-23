package com.tapbi.spark.basejetpackcompose.data.model

import com.google.gson.annotations.SerializedName

data class CheckUpdateResponse(
    @SerializedName("check_change")
    val checkChangeData: CheckChangeData,

    @SerializedName("updated_change")
    val listThemeUpdate: MutableList<ThemeItem>
)