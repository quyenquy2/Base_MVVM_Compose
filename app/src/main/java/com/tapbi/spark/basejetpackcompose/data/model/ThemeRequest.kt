package com.tapbi.spark.basejetpackcompose.data.model

import com.google.gson.annotations.SerializedName

data class ThemeRequest(
    @SerializedName("id_category")
    val idCategory: Int
)