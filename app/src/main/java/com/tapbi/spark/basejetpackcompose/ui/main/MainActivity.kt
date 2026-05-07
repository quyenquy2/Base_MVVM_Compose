package com.tapbi.spark.basejetpackcompose.ui.main

import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.tapbi.spark.basejetpackcompose.navigation.Navigation
import com.tapbi.spark.basejetpackcompose.ui.base.BaseActivity
import com.tapbi.spark.basejetpackcompose.ui.theme.AppTheme

class MainActivity : BaseActivity<MainViewModel>() {
    override fun getViewModel(): Class<MainViewModel> {
        return MainViewModel::class.java
    }

    override fun setupView(savedInstanceState: Bundle?) {
        setContent {
            AppTheme {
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

