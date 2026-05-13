package com.tapbi.spark.basejetpackcompose.navigation.utils

import android.content.Context
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import javax.inject.Inject

interface MainNavigator {

    fun openOnboardingFromLanguage()

    fun openLanguageFromSplash()

    fun openHomeFromOnboard()

    fun popBackStack()

    fun navigateTo(route: String)

    fun finishApp()
}

internal class MainNavigatorImpl @Inject constructor(
    private val context: Context,
    private val routeNavigation: RouteNavigation,
) : MainNavigator {

    override fun openOnboardingFromLanguage() {
        routeNavigation.navigate(
            NavigationScreen.OnboardScreen.route,
            popToRoute = NavigationScreen.LanguageScreen.route,
            inclusive = true,
        )
    }

    override fun openLanguageFromSplash() {
        routeNavigation.navigate(
            NavigationScreen.LanguageScreen.route,
            popToRoute = NavigationScreen.SplashScreen.route,
            inclusive = true,
        )
    }

    override fun openHomeFromOnboard() {
        routeNavigation.navigate(
            NavigationScreen.HomeScreen.route,
            popToRoute = NavigationScreen.OnboardScreen.route,
            inclusive = true,
        )
    }

    override fun popBackStack() {
        routeNavigation.pop()
    }

    override fun navigateTo(route: String) {
        routeNavigation.navigate(route)
    }


    override fun finishApp() {
        routeNavigation.finishApp()
    }
}
