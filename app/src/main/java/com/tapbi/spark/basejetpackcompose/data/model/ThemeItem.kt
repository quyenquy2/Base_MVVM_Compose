package com.tapbi.spark.basejetpackcompose.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import com.tapbi.spark.basejetpackcompose.common.Constant

@Entity(Constant.TABLE_ITEM_THEME)
data class ThemeItem(
    @PrimaryKey
    @SerializedName("id_theme")
    val idTheme: Int,

    @SerializedName("isPro")
    val isPro: Boolean = true,

    @SerializedName("name_category")
    val nameCategory: String,

    @SerializedName("thumb")
    val thumb: String,

    @SerializedName("data")
    val data: String,

    @SerializedName("id_category")
    val idCategory: Int,

    var purchase: Boolean = false
) {
    fun getNameInStorage(): String {
        val s = data.split("/")
        return s[s.size - 1].split(".")[0]
    }
}