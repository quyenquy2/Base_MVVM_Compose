package com.tapbi.spark.basejetpackcompose.data.repository

import android.util.Log
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.tapbi.spark.basejetpackcompose.common.Constant
import com.tapbi.spark.basejetpackcompose.common.models.LoadDataState
import com.tapbi.spark.basejetpackcompose.data.dao.PageTemplateDao
import com.tapbi.spark.basejetpackcompose.data.local.SharedPreferenceHelper
import com.tapbi.spark.basejetpackcompose.data.model.ListPageTemplate
import com.tapbi.spark.basejetpackcompose.data.model.PageTemplateUpdate
import com.tapbi.spark.basejetpackcompose.data.model.ResultListPageTemplate
import com.tapbi.spark.basejetpackcompose.data.remote.ThemeApi
import javax.inject.Inject

class ThemeRepository @Inject constructor(
    val mPrefHelper: SharedPreferenceHelper,
    val pageTemplateDao: PageTemplateDao,
    val themeApi: ThemeApi
) {

    suspend fun getThemes(): ResultListPageTemplate {
        try {
            val listPageTemplate = pageTemplateDao.getAllList()
            val versionGetData = FirebaseRemoteConfig.getInstance()
                .getLong(Constant.FIREBASE_REMOTE_VERSION_UPDATE_THEME)
            val currentVersionGetData =
                mPrefHelper.getLong(Constant.FIREBASE_REMOTE_VERSION_UPDATE_THEME)

            if (listPageTemplate.isEmpty() || currentVersionGetData < versionGetData) {
                val data = getUpdateTheme(currentVersionGetData)
                data?.apply {
                    pageTemplateDao.insert(list)
                    val dataCheckChange = dataCheckChange
                    mPrefHelper.putLong(
                        Constant.FIREBASE_REMOTE_VERSION_UPDATE_THEME,
                        dataCheckChange.version.toLong()
                    )
                }
            }
            return getListTheme()
        } catch (_: Exception) {
            return ResultListPageTemplate(LoadDataState.ERROR, listOf())
        }
    }

    private suspend fun getListTheme(): ResultListPageTemplate {
        try {
            val listCheck = pageTemplateDao.getAllList()
            if (listCheck.isNotEmpty()) {
                return ResultListPageTemplate(LoadDataState.SUCCESS, listCheck)
            } else {
                val data = getThemeFromServer()
                return if (data != null) {
                    pageTemplateDao.insert(data.list)
                    val sortedList = data.list.sortedByDescending { it.id }
                    ResultListPageTemplate(LoadDataState.SUCCESS, sortedList)
                } else {
                    ResultListPageTemplate(LoadDataState.ERROR, listOf())
                }
            }
        } catch (_: Exception) {
            return ResultListPageTemplate(LoadDataState.ERROR, listOf())
        }
    }

    private suspend fun getUpdateTheme(version: Long): PageTemplateUpdate? {
        return try {
            val xApiKey =
                FirebaseRemoteConfig.getInstance().getString(Constant.FIREBASE_CONFIG_X_API_KEY)
            themeApi.getUpdateTheme(xApiKey, mapOf("version" to version.toInt()))
        } catch (e: Exception) {
            Log.e("HaiPd", "getUpdateTheme: "+e.message )
            null
        }
    }

    private suspend fun getThemeFromServer(): ListPageTemplate? {
        return try {
            val xApiKey =
                FirebaseRemoteConfig.getInstance().getString(Constant.FIREBASE_CONFIG_X_API_KEY)
            themeApi.getThemes(xApiKey)
        } catch (_: Exception) {
            null
        }
    }
}