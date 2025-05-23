package com.tapbi.spark.basejetpackcompose.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.tapbi.spark.basejetpackcompose.common.Constant
import com.tapbi.spark.basejetpackcompose.data.dao.ItemThemeDao
import com.tapbi.spark.basejetpackcompose.data.model.ThemeItem


@Database(
    entities = [ThemeItem::class],
    version = Constant.DB_VERSION
)
abstract class CallScreenDatabase : RoomDatabase() {

    abstract val itemThemeDao: ItemThemeDao

    companion object {
        val MIGRATION_1_2: Migration = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
            }
        }
    }
}