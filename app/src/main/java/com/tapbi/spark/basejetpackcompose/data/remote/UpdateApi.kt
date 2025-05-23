package com.tapbi.spark.basejetpackcompose.data.remote

import com.tapbi.spark.basejetpackcompose.common.Constant
import com.tapbi.spark.basejetpackcompose.data.model.CallScreenRequest
import com.tapbi.spark.basejetpackcompose.data.model.CheckUpdateResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface UpdateApi {
    @POST(Constant.CHECK_UPDATE)
    suspend fun checkUpdate(@Body request: CallScreenRequest): CheckUpdateResponse
}