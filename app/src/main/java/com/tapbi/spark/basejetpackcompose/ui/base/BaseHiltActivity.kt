package com.tapbi.spark.basejetpackcompose.ui.base

import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity
import com.tapbi.spark.basejetpackcompose.data.local.SharedPreferenceHelper
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
abstract class BaseHiltActivity : AppCompatActivity() {
    @Inject
    lateinit var mPrefHelper: SharedPreferenceHelper
}