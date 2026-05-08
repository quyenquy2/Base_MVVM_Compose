package com.tapbi.spark.basejetpackcompose.ui.main.splash

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.rememberLottieComposition
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {
    UpdateUI()
    LaunchedEffect(Unit) {
        delay(2000)
        navController.navigate(NavigationScreen.LanguageScreen.route){
            popUpTo(NavigationScreen.SplashScreen.route) { inclusive = true }
        }
    }
}

@Composable
fun UpdateUI() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val composition by rememberLottieComposition(LottieCompositionSpec.Asset("splash.json"))
        LottieAnimation(
            composition = composition
        )

    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    UpdateUI()
}
