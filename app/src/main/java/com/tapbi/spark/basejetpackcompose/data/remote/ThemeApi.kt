package com.tapbi.spark.basejetpackcompose.data.remote

import com.tapbi.spark.basejetpackcompose.common.Constant
import com.tapbi.spark.basejetpackcompose.data.model.DataTheme
import com.tapbi.spark.basejetpackcompose.data.model.ThemeRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface ThemeApi {
    @POST(Constant.PATH_THEME)
    suspend fun getThemes(@Body request: ThemeRequest): DataTheme
}