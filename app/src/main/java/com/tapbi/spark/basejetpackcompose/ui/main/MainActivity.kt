package com.tapbi.spark.basejetpackcompose.ui.main

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.tapbi.spark.basejetpackcompose.navigation.Navigation
import com.tapbi.spark.basejetpackcompose.ui.base.BaseActivity
import com.tapbi.spark.basejetpackcompose.ui.theme.BaseJetpackComposeTheme

class MainActivity : BaseActivity<MainViewModel>() {
    override fun getViewModel(): Class<MainViewModel> {
        return MainViewModel::class.java
    }

    override fun setupView(savedInstanceState: Bundle?) {
        setContent {
            BaseJetpackComposeTheme(darkTheme = true) {
                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background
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

