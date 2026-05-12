package com.tapbi.spark.basejetpackcompose.di

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import android.preference.PreferenceManager
import androidx.room.Room
import com.tapbi.spark.basejetpackcompose.common.Constant
import com.tapbi.spark.basejetpackcompose.data.dao.PageTemplateDao
import com.tapbi.spark.basejetpackcompose.data.database.AppDatabase
import com.tapbi.spark.basejetpackcompose.data.local.SharedPreferenceHelper
import com.tapbi.spark.basejetpackcompose.data.network.RetrofitClient
import com.tapbi.spark.basejetpackcompose.data.remote.ThemeApi
import com.tapbi.spark.basejetpackcompose.data.repository.ThemeRepository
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
    fun provideRoomDb(context: Application): AppDatabase {
        return Room.databaseBuilder(context, AppDatabase::class.java, Constant.DB_NAME)
            .fallbackToDestructiveMigration().addMigrations(AppDatabase.MIGRATION_1_2)
            .build()
    }

    @Provides
    @Singleton
    fun pageTemplateDao(db: AppDatabase): PageTemplateDao {
        return db.pageTemplateDao()
    }

    //api
    @Provides
    @Singleton
    fun dataThemeApi(): ThemeApi {
        return RetrofitClient.getThemeApi(Constant.BASE_URL)
    }

    @Provides
    @Singleton
    fun themeRepository(
        sharedPreferences: SharedPreferenceHelper,
        dao: PageTemplateDao,
        api: ThemeApi
    ): ThemeRepository {
        return ThemeRepository(sharedPreferences, dao, api)
    }

}