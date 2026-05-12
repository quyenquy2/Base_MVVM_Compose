package com.tapbi.spark.basejetpackcompose.navigation

import android.content.Context
import javax.inject.Inject

interface MainNavigator {
    fun openHome()

    fun openOnboardingFromLanguage()

    fun popBackStack()

    fun navigateTo(route: String)

    fun finishApp()
}

internal class MainNavigatorImpl @Inject constructor(
    private val context: Context,
    private val routeNavigation: RouteNavigation,
) : MainNavigator {
    override fun openHome() {
        routeNavigation.navigate(NavigationScreen.HomeScreen.route)
    }

    override fun openOnboardingFromLanguage() {
        routeNavigation.navigate(
            NavigationScreen.OnboardScreen.route,
            popToRoute = NavigationScreen.LanguageScreen.route,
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
