package com.tapbi.spark.basejetpackcompose.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.tapbi.spark.basejetpackcompose.di.MainComponent
import com.tapbi.spark.basejetpackcompose.ui.main.home.HomeScreen
import com.tapbi.spark.basejetpackcompose.ui.main.language.LanguageScreen
import com.tapbi.spark.basejetpackcompose.ui.main.language.LanguageViewModel
import com.tapbi.spark.basejetpackcompose.ui.main.onboard.OnboardScreen
import com.tapbi.spark.basejetpackcompose.ui.main.splash.SplashScreen

@Composable
fun Navigation(
    component: MainComponent,
    navController: NavHostController,
) {
    NavHost(navController, startDestination = NavigationScreen.LanguageScreen.route) {
        composable(NavigationScreen.SplashScreen.route) {
            SplashScreen(
                navController = navController
            )
        }
        animatedComposable(
            NavigationScreen.OnboardScreen.route,
            animType = NavAnimType.SlideAndFade
        ) {
            OnboardScreen(navController)
        }
        animatedComposable(
            NavigationScreen.LanguageScreen.route,
            animType = NavAnimType.Expand
        ) {
            val viewModel: LanguageViewModel =
                viewModel {
                    component.languageViewModel()
                }

            LanguageScreen(viewModel)
        }
        animatedComposable(
            NavigationScreen.HomeScreen.route,
            animType = NavAnimType.Elevate) {
            HomeScreen(navController)
        }
    }
}

