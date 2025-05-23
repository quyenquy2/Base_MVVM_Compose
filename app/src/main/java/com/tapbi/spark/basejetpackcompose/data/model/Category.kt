package com.tapbi.spark.basejetpackcompose.data.model

data class Category(
    val idCategory: Int,
    val nameCategory: String,
    val themeItems: List<ThemeItem>
)