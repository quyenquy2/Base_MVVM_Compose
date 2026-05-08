package com.tapbi.spark.basejetpackcompose.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.runtime.Composable
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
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
            LanguageScreen(navController)
        }
        animatedComposable(
            NavigationScreen.HomeScreen.route,
            animType = NavAnimType.Elevate) {
            HomeScreen(navController)
        }
    }
}

