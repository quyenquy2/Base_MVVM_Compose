package com.tapbi.spark.basejetpackcompose.data.network

import com.tapbi.spark.basejetpackcompose.data.remote.ThemeApi
import com.tapbi.spark.basejetpackcompose.data.remote.UpdateApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RetrofitClient {
    companion object {

        private fun getRetrofitInstance(url: String): Retrofit {
            return Retrofit.Builder().baseUrl(url)
                .addConverterFactory(GsonConverterFactory.create()).build()
        }

        fun getDataTheme(url: String): ThemeApi {
            return getRetrofitInstance(url).create(ThemeApi::class.java)
        }

        fun getCheckUpdate(url: String): UpdateApi {
            return getRetrofitInstance(url).create(UpdateApi::class.java)
        }
    }
}