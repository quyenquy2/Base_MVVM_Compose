package com.tapbi.spark.basejetpackcompose.ui.main

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalResources
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.flowWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.ironman.spark.billing.BillingManager
import com.tapbi.spark.ads_sdk.feature.enableAutoRefresh
import com.tapbi.spark.ads_sdk.feature.enableShowOpenForeground
import com.tapbi.spark.ads_sdk.feature.initWaitingBillingAndRemoteConfig
import com.tapbi.spark.ads_sdk.utils.isAdmobInitialized
import com.tapbi.spark.basejetpackcompose.App
import com.tapbi.spark.basejetpackcompose.R
import com.tapbi.spark.basejetpackcompose.di.MainComponent
import com.tapbi.spark.basejetpackcompose.extension.initAdsAndLoadAds
import com.tapbi.spark.basejetpackcompose.extension.safeNavigate
import com.tapbi.spark.basejetpackcompose.navigation.Navigation
import com.tapbi.spark.basejetpackcompose.navigation.NavigationScreen
import com.tapbi.spark.basejetpackcompose.navigation.utils.NavTransaction
import com.tapbi.spark.basejetpackcompose.navigation.utils.ScreenRoute
import com.tapbi.spark.basejetpackcompose.providers.LocalIsPro
import com.tapbi.spark.basejetpackcompose.ui.base.BaseActivity
import com.tapbi.spark.ui_common_sdk.foundation.AppTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.takeWhile
import kotlinx.coroutines.launch
import timber.log.Timber

@AndroidEntryPoint
class MainActivity : BaseActivity<MainViewModel>(), BillingManager.OnBillingListener {
    private lateinit var navController: NavHostController

    override fun getViewModel(): Class<MainViewModel> {
        return MainViewModel::class.java
    }

    override fun updateWhenBecomePro(isPro: Boolean) {
        super.updateWhenBecomePro(isPro)
        Timber.e("HaiPd updateWhenBecomePro: $isPro")
        viewModel.updatePremium(isPro)
        enableShowOpenForeground(!isPro, App.instance)
    }

    override fun setupView(savedInstanceState: Bundle?) {
        viewModel.updatePremium(isPro)
        setContent {
            navController = rememberNavController()
            val context = LocalContext.current
            val rs = LocalResources.current
            val mainUiState by viewModel.uiState.collectAsStateWithLifecycle()
            val resources = remember(mainUiState.currentLocale) {
                val config = Configuration(rs.configuration).apply {
                    setLocale(mainUiState.currentLocale)
                }
                context.createConfigurationContext(config).resources
            }

            val component: MainComponent by lazy {
                MainComponent.build(
                    context,
                    navController,
                )
            }

            // Lắng nghe di chuyển màn hình, nhận event từ các viewmodel
            LaunchedEffect(Unit) {
                launch {
                    navController.currentBackStackEntryFlow.collect { entry ->
                        if (!isAdmobInitialized()) {
                            val currentRoute = entry.destination.route
                            if (currentRoute != NavigationScreen.SplashScreen.route) {
                                initAdsAndLoadAds()
                            }
                        }
                    }
                }
                component
                    .routeNavigation()
                    .navTransaction
                    .flowWithLifecycle(
                        lifecycle,
                        Lifecycle.State.STARTED,
                    )
                    .takeWhile {
                        component
                            .routeNavigation()
                            .getScreenRoute() == ScreenRoute.HOME
                    }.collectLatest {
                        when (it) {
                            is NavTransaction.NavigateToRoute -> {
                                navController.safeNavigate(route = it.route) {
                                    launchSingleTop = true
                                }
                            }

                            NavTransaction.Pop -> {
                                navController.popBackStack()
                            }

                            is NavTransaction.PopToRoute -> {
                                navController.popBackStack(
                                    route = it.route,
                                    inclusive = it.inclusive,
                                )
                            }

                            is NavTransaction.SetPreviousBackstackArgument<*> -> {
                                navController.previousBackStackEntry?.savedStateHandle?.set(
                                    it.key,
                                    it.value,
                                )
                            }

                            is NavTransaction.SetBackstackArgument<*> -> {
                                val route = it.route
                                val key = it.key
                                val value = it.value
                                try {
                                    val entry = navController.getBackStackEntry(route)
                                    entry.savedStateHandle[key] = value
                                } catch (e: Exception) {
                                    e.printStackTrace()
                                }
                            }

                            is NavTransaction.FinishApp -> {
                                finish()
                            }
                        }
                    }
            }

            CompositionLocalProvider(
                LocalResources provides resources,
                LocalIsPro provides mainUiState.isPro
//                LocalIsPro provides true
            ) {
                AppTheme(themeType = mainUiState.theme) {
                    Scaffold(
                        containerColor = AppTheme.color.colorBackgroundWindow
                    ) { innerPadding ->
                        Navigation(innerPadding, component, navController, mainUiState.onPurchased)
                    }
                }
            }
        }
    }

    override fun onUpdatePurchased(
        isPro: Boolean,
        needShowMessage: Boolean,
        needReload: Boolean
    ) {
        runOnUiThread {
            if (needShowMessage) {
                var messageShow = getString(R.string.purchase_success)
                if (!isPro) {
                    messageShow = getString(R.string.pro_restore_failed)
                }
                Toast.makeText(
                    this@MainActivity,
                    messageShow,
                    Toast.LENGTH_SHORT
                ).show()
            }
            if (needReload && isPro) {
                viewModel.updateWhenPurchased(true)
            }
        }
        enableShowOpenForeground(!isPro, App.instance)
        if (!isPro) {
            val currentRoute = navController.currentBackStackEntry?.destination?.route
            if (currentRoute != NavigationScreen.PremiumScreen.route) {
                initAdsAndLoadAds()
                viewModel.updateWhenPurchased(false)
            }
        } else {
            enableAutoRefresh(false)
        }
    }

    override fun onUpdatePurchasedItem(
        productId: String,
        success: Boolean,
        purchaseToken: String?
    ) {
    }
}

