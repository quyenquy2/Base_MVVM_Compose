package com.tapbi.spark.basejetpackcompose.ui.theme

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import com.tapbi.spark.basejetpackcompose.R

@Immutable
data class DrawableApp(
    @param:DrawableRes val icActiveRadio: Int = R.drawable.ic_actived_radio_button,
    @param:DrawableRes val icBack: Int = R.drawable.ic_back,
    @param:DrawableRes val icDone: Int = R.drawable.ic_done,
    @param:DrawableRes val icStartOff: Int = R.drawable.ic_star_off,
    @param:DrawableRes val icStartOn: Int = R.drawable.ic_star_on,
    @param:DrawableRes val imgOnboard1: Int = R.drawable.onboarding_image_1,
    @param:DrawableRes val imgOnboard2: Int = R.drawable.onboarding_image_2,
    @param:DrawableRes val imgOnboard3: Int = R.drawable.onboarding_image_3
)

internal val LocalAppDrawable = staticCompositionLocalOf { drawableDefault }

val drawableDefault = DrawableApp()