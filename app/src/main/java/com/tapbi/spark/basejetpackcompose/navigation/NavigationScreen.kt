package com.tapbi.spark.basejetpackcompose.navigation

sealed class NavigationScreen(
    val route: String,
) {
    data object SplashScreen : NavigationScreen("SplashScreen")
    data object LanguageScreen : NavigationScreen("LanguageScreen")
    data object OnboardScreen : NavigationScreen("OnboardScreen")
    data object HomeScreen : NavigationScreen("HomeScreen")
    data object PremiumScreen : NavigationScreen("PremiumScreen")
}