package com.tapbi.spark.basejetpackcompose.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.tapbi.spark.basejetpackcompose.ui.main.home.HomeScreen
import com.tapbi.spark.basejetpackcompose.ui.main.language.LanguageScreen
import com.tapbi.spark.basejetpackcompose.ui.main.onboard.OnboardScreen
import com.tapbi.spark.basejetpackcompose.ui.main.splash.SplashScreen

@Composable
fun Navigation(
    navController: NavHostController,
) {
    NavHost(navController, startDestination = NavigationScreen.LanguageScreen.route) {
        composable(NavigationScreen.SplashScreen.route) {
            SplashScreen(
                navController = navController
            )
        }
        composable(NavigationScreen.OnboardScreen.route) {
            OnboardScreen(
                navController = navController
            )
        }
        composable(NavigationScreen.LanguageScreen.route) {
            LanguageScreen(
                navController = navController
            )
        }
        composable(NavigationScreen.HomeScreen.route) {
            HomeScreen(
                navController = navController
            )
        }
    }

}

