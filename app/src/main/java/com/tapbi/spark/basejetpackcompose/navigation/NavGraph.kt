package com.tapbi.spark.basejetpackcompose.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.tapbi.spark.basejetpackcompose.di.MainComponent
import com.tapbi.spark.basejetpackcompose.navigation.utils.NavAnimType
import com.tapbi.spark.basejetpackcompose.navigation.utils.animatedComposable
import com.tapbi.spark.basejetpackcompose.ui.main.home.HomeScreen
import com.tapbi.spark.basejetpackcompose.ui.main.home.HomeViewModel
import com.tapbi.spark.basejetpackcompose.ui.main.language.LanguageScreen
import com.tapbi.spark.basejetpackcompose.ui.main.language.LanguageViewModel
import com.tapbi.spark.basejetpackcompose.ui.main.onboard.OnboardScreen
import com.tapbi.spark.basejetpackcompose.ui.main.onboard.OnboardViewModel
import com.tapbi.spark.basejetpackcompose.ui.main.premium.PremiumScreen
import com.tapbi.spark.basejetpackcompose.ui.main.premium.PremiumViewModel
import com.tapbi.spark.basejetpackcompose.ui.main.splash.SplashScreen
import com.tapbi.spark.basejetpackcompose.ui.main.splash.SplashViewModel

@Composable
fun Navigation(
    component: MainComponent,
    navController: NavHostController,
    isPro: Boolean,
    onPurchased: Boolean
) {
    NavHost(navController, startDestination = NavigationScreen.LanguageScreen.route) {
        composable(NavigationScreen.SplashScreen.route) {
            val viewModel: SplashViewModel =
                viewModel {
                    component.splashViewModel()
                }
            SplashScreen(viewModel, isPro)
        }
        animatedComposable(
            NavigationScreen.OnboardScreen.route,
            animType = NavAnimType.SlideAndFade
        ) {
            val viewModel: OnboardViewModel =
                viewModel {
                    component.onboardViewModel()
                }
            OnboardScreen(viewModel, isPro)
        }
        animatedComposable(
            NavigationScreen.LanguageScreen.route,
            animType = NavAnimType.Expand
        ) {
            val viewModel: LanguageViewModel =
                viewModel {
                    component.languageViewModel()
                }

            LanguageScreen(viewModel, isPro)
        }
        animatedComposable(
            NavigationScreen.HomeScreen.route,
            animType = NavAnimType.Elevate
        ) {
            val viewModel: HomeViewModel =
                viewModel {
                    component.homeViewModel()
                }
            HomeScreen(viewModel, isPro)
        }
        animatedComposable(
            NavigationScreen.PremiumScreen.route,
            animType = NavAnimType.Elevate
        ) {
            val viewModel: PremiumViewModel =
                viewModel {
                    component.premiumViewModel()
                }
            PremiumScreen(viewModel,onPurchased)
        }
    }
}

