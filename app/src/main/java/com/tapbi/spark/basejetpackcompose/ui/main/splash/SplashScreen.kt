package com.tapbi.spark.basejetpackcompose.ui.main.splash

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.rememberLottieComposition
import com.tapbi.spark.ads_sdk.feature.showAdsOpen
import com.tapbi.spark.basejetpackcompose.R
import com.tapbi.spark.basejetpackcompose.extension.initAdAndLoadAds
import com.tapbi.spark.basejetpackcompose.ui.main.MainActivity
import com.tapbi.spark.ui_common_sdk.components.ui.NormalText
import com.tapbi.spark.ui_common_sdk.extension.OnLifecycleOwnerChanged
import com.tapbi.spark.ui_common_sdk.foundation.AppTheme
import com.tapbi.spark.ui_common_sdk.foundation.grid_x2_5
import com.tapbi.spark.ui_common_sdk.foundation.grid_x5

@SuppressLint("ContextCastToActivity")
@Composable
fun SplashScreen(splashViewModel: SplashViewModel, isPro: Boolean) {
    val uiState by splashViewModel.uiState.collectAsStateWithLifecycle()
    val latestActivity = LocalContext.current as? MainActivity

    LaunchedEffect(uiState.adInitRequestId) {
        if (uiState.adInitRequestId == 0L) return@LaunchedEffect
        val act = latestActivity ?: return@LaunchedEffect
        if (act.isFinishing || act.isDestroyed) return@LaunchedEffect
        act.initAdAndLoadAds(
            nextScreen = { splashViewModel.onSplashAdFlowReadyToContinue() },
            loadAdsOpen = {
                if (!act.isFinishing && !act.isDestroyed) {
                    showAdsOpen(act) {
                        splashViewModel.onSplashAdFlowReadyToContinue()
                    }
                }
            },
        )
    }

    UpdateUI(uiState)
    OnLifecycleOwnerChanged(
        onCreate = {
            splashViewModel.initConsent(isPro)
        },
        onResume = {
            splashViewModel.nextScreen()
        },
    )
}

@Composable
fun UpdateUI(uiState: SplashUiState) {
    val composition by rememberLottieComposition(
        LottieCompositionSpec.Asset(AppTheme.assetsData.splash)
    )

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        LottieAnimation(
            composition = composition,
            modifier = Modifier.align(Alignment.Center)
        )
        ShowLoading(
            uiState.isPremium,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = grid_x5)
        )
    }
}

@Composable
fun ShowLoading(showLoading: Boolean, modifier: Modifier = Modifier) {
    if (!showLoading) {
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(grid_x2_5)
        ) {

            NormalText(
                text = stringResource(R.string.loading_ads)
            )

            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth(0.4f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    UpdateUI(SplashUiState.EMPTY)
}

