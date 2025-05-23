package com.tapbi.spark.basejetpackcompose.data.model

import com.google.gson.annotations.SerializedName

data class CheckChangeData(
    @SerializedName("id_change")
    val idChange: Int,

    @SerializedName("version_update_icon")
    val versionUpdateIcon: Int,

    @SerializedName("version_update_wallpaper")
    val versionUpdateWallpaper: Int,

    @SerializedName("version_update")
    val versionUpdate: Int,

    @SerializedName("total_category")
    val totalCategory: Int
)