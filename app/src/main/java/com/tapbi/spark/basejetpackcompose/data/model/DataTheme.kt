package com.tapbi.spark.basejetpackcompose.data.model

import com.google.gson.annotations.SerializedName

data class DataTheme (
    @SerializedName("Items")
    val items: MutableList<ThemeItem>,

    @SerializedName("LastVersion")
    val lastVersion: Int
)