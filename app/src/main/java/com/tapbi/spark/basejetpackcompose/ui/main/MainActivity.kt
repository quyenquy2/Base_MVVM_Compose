package com.tapbi.spark.basejetpackcompose.ui.main

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.tapbi.spark.basejetpackcompose.navigation.Navigation
import com.tapbi.spark.basejetpackcompose.ui.base.BaseActivity
import com.tapbi.spark.ui_common_sdk.foundation.AppTheme
import com.tapbi.spark.ui_common_sdk.foundation.ThemeType

class MainActivity : BaseActivity<MainViewModel>() {
    override fun getViewModel(): Class<MainViewModel> {
        return MainViewModel::class.java
    }

    override fun setupView(savedInstanceState: Bundle?) {
        setContent {
            val themeType =
                remember {
                    mutableStateOf(ThemeType.USER_DEFAULT)
                }
            AppTheme(themeType = themeType.value) {
                Scaffold(
                    containerColor = AppTheme.color.colorBackgroundWindow
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                    ) {
                        Navigation(rememberNavController())
                    }
                }
            }
        }
    }
}

