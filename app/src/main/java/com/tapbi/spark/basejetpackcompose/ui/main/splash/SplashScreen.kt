package com.tapbi.spark.basejetpackcompose.ui.main.splash

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    UpdateUI()
    LaunchedEffect(Unit) {
        delay(2000)
        navController.navigate(NavigationScreen.LanguageScreen.route)
    }
}

@Composable
fun UpdateUI() {
    Box(modifier = Modifier.background(Color.White).fillMaxSize(),   contentAlignment = Alignment.Center) {
        val composition by rememberLottieComposition(LottieCompositionSpec.Asset("splash.json"))
        val progress by animateLottieCompositionAsState(composition)
        LottieAnimation(
            composition = composition,
            progress = { progress }
        )

    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    UpdateUI()
}
