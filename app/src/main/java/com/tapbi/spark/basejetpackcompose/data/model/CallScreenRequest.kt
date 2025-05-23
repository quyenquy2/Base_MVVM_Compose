package com.tapbi.spark.basejetpackcompose.data.model

import com.google.gson.annotations.SerializedName

data class CallScreenRequest (
    @SerializedName("version_update")
    val versionUpdate: Int
)