package com.tapbi.spark.basejetpackcompose.data.repository

import com.tapbi.spark.basejetpackcompose.common.Constant
import com.tapbi.spark.basejetpackcompose.data.dao.ItemThemeDao
import com.tapbi.spark.basejetpackcompose.data.model.CallScreenRequest
import com.tapbi.spark.basejetpackcompose.data.model.Category
import com.tapbi.spark.basejetpackcompose.data.model.CheckUpdateResponse
import com.tapbi.spark.basejetpackcompose.data.model.DataTheme
import com.tapbi.spark.basejetpackcompose.data.model.ThemeItem
import com.tapbi.spark.basejetpackcompose.data.model.ThemeRequest
import com.tapbi.spark.basejetpackcompose.data.remote.ThemeApi
import com.tapbi.spark.basejetpackcompose.data.remote.UpdateApi
import com.tapbi.spark.basejetpackcompose.utils.ZipUtils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import javax.inject.Inject

class CallScreenRepository @Inject constructor(
    private val themeApi: ThemeApi,
    private val updateApi: UpdateApi,
    private val themeDao: ItemThemeDao,
) {

    //region load from server
    suspend fun loadCategoryTheme(): MutableList<Category> {
        val listCategory: MutableList<Category> = arrayListOf()
        val listTem: MutableList<ThemeItem> = themeDao.getListThemes()


        if (listTem.isEmpty()) {
            val themeUpdate = getCheckUpdate(0)
            themeUpdate.apply {
                themeDao.insertThemes(listThemeUpdate)
            }
        }

        val smallLists = mutableListOf<Deferred<Category>>()

        for (i in 5 downTo 1) {
            val id = i * 1000
            smallLists.add(CoroutineScope(Dispatchers.IO).async { getThemesByCategoryId(id) })
        }

        smallLists.awaitAll().let {
            listCategory.addAll(it)
        }

        return listCategory
    }

    private suspend fun getThemesByCategoryId(id: Int): Category {
        val category: Category
        val list = themeDao.getThemesByCategoryId(id)
        if (list.isEmpty()) {
            val dataTheme = getThemeFromServer(id)
            val themes = dataTheme.items
            themeDao.insertThemes(themes)

            category = Category(
                id,
                themes[0].nameCategory,
                themes.sortedByDescending { it.idTheme }
            )
        } else {
            category = Category(
                id,
                list[0].nameCategory,
                list
            )
        }

        return category
    }



    private suspend fun getThemeFromServer(idCategory: Int): DataTheme {
        return themeApi.getThemes(ThemeRequest(idCategory))
    }

    private suspend fun getCheckUpdate(version: Long): CheckUpdateResponse {
        return updateApi.checkUpdate(CallScreenRequest(version.toInt()))
    }

    //endregion
    //region download
    suspend fun downloadZip(url: String): Boolean {
        val deffer = CoroutineScope(Dispatchers.IO).async { ZipUtils.downloadZip(url) }
        return deffer.await()
    }

    suspend fun getThemeItemById(id: Int): ThemeItem? {
        return themeDao.getThemeItemById(id)
    }
}