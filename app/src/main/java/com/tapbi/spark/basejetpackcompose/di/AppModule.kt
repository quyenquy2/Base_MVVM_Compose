package com.tapbi.spark.basejetpackcompose.di

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import android.preference.PreferenceManager
import androidx.room.Room
import com.tapbi.spark.basejetpackcompose.common.Constant
import com.tapbi.spark.basejetpackcompose.data.dao.ItemThemeDao
import com.tapbi.spark.basejetpackcompose.data.database.CallScreenDatabase
import com.tapbi.spark.basejetpackcompose.data.local.SharedPreferenceHelper
import com.tapbi.spark.basejetpackcompose.data.network.RetrofitClient
import com.tapbi.spark.basejetpackcompose.data.remote.ThemeApi
import com.tapbi.spark.basejetpackcompose.data.remote.UpdateApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Provides
    @Singleton
    fun provideSharePre(@ApplicationContext context: Context): SharedPreferences {
        return PreferenceManager.getDefaultSharedPreferences(context)
    }

    @Provides
    @Singleton
    fun provideSharedPreference(sharedPreferences: SharedPreferences): SharedPreferenceHelper {
        return SharedPreferenceHelper(sharedPreferences)
    }

    @Provides
    @Singleton
    fun provideRoomDb(context: Application): CallScreenDatabase {
        return Room.databaseBuilder(context, CallScreenDatabase::class.java, Constant.DB_NAME)
            .fallbackToDestructiveMigration().addMigrations(CallScreenDatabase.MIGRATION_1_2)
            .build()
    }

    @Provides
    @Singleton
    fun provideItemThemeDao(db: CallScreenDatabase): ItemThemeDao {
        return db.itemThemeDao
    }

    //api
    @Provides
    @Singleton
    fun dataThemeApi(): ThemeApi {
        return RetrofitClient.getDataTheme(Constant.API_URL_DATA_THEME)
    }

    @Provides
    @Singleton
    fun dataUpdateApi(): UpdateApi {
        return RetrofitClient.getCheckUpdate(Constant.API_URL_CHECK_UPDATE)
    }

}