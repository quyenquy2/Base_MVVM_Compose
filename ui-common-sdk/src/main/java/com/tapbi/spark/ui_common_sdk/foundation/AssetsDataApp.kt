package com.tapbi.spark.ui_common_sdk.foundation

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf

object AssetsDefinition {
    const val SplashJson = "splash.json"
}

@Immutable
data class AssetsDataApp(
    val splash: String
)


internal val LocalAppAssetsData = staticCompositionLocalOf { assetsDataDefault }

val assetsDataDefault =
    AssetsDataApp(
        splash = AssetsDefinition.SplashJson,

        )

val assetsDataApprove =
    AssetsDataApp(
        splash = AssetsDefinition.SplashJson,

        )