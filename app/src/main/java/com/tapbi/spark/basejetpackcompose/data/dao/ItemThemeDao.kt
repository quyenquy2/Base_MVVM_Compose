package com.tapbi.spark.basejetpackcompose.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.tapbi.spark.basejetpackcompose.data.model.ThemeItem

@Dao
interface ItemThemeDao {
    @Query("select * from table_item_theme")
    suspend fun getListThemes(): MutableList<ThemeItem>

    @Query("select * from table_item_theme where idCategory = :id ORDER BY idTheme DESC")
    suspend fun getThemesByCategoryId(id: Int): MutableList<ThemeItem>

    @Query("select * from table_item_theme where idTheme = :id")
    suspend fun getThemeItemById(id: Int): ThemeItem?

    @Insert
    suspend fun insertThemes(themes: List<ThemeItem>)

    @Insert
    suspend fun insertTheme(theme: ThemeItem)

    @Update
    suspend fun update(theme: ThemeItem)
}