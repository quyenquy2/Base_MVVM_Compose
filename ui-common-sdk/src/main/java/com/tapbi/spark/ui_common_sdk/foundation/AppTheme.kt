package com.tapbi.spark.ui_common_sdk.foundation

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.LocalOverscrollFactory
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AppTheme(
    themeType: ThemeType = ThemeType.USER_DEFAULT,
    content: @Composable () -> Unit
) {
    val (colors, drawable, brush) =
        if (themeType == ThemeType.USER_DEFAULT) {
            Triple(colorApprove, drawableApprove, brushApprove)
        } else {
            Triple(colorDefault, drawableDefault, brushDefault)
        }
    CompositionLocalProvider(
        LocalOverscrollFactory provides null,
        LocalAppColor provides colors,
        LocalAppDrawable provides drawable,
        LocalAppBrush provides brush
    ) {
        MaterialTheme(
            typography = TypographyApp().materialTypography,
            shapes = ShapeApp.materialShapes,
            content = content,
        )
    }
}

object AppTheme {
    val color: ColorApp
        @Composable
        get() = LocalAppColor.current

    val drawable: DrawableApp
        @Composable
        get() = LocalAppDrawable.current

    val brush: AppBrush
        @Composable
        get() = LocalAppBrush.current

    val typography: TypographyApp
        @Composable
        get() = TypographyApp()
}