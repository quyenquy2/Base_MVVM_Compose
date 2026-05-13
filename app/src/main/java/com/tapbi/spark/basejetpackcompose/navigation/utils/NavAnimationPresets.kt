package com.tapbi.spark.basejetpackcompose.navigation.utils

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandIn
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable

fun NavGraphBuilder.animatedComposable(
    route: String,
    animType: NavAnimType = NavAnimType.Horizontal,
    content: @Composable (NavBackStackEntry) -> Unit
) {
    composable(
        route = route,
        enterTransition = {
            when (animType) {
                NavAnimType.SlideAndFade -> {
                    slideInHorizontally(
                        initialOffsetX = { it / 3 },
                        animationSpec = tween(600)
                    ) + fadeIn(tween(600))
                }

                NavAnimType.Expand -> {
                    expandIn(expandFrom = Alignment.Center, animationSpec = tween(500)) + scaleIn(
                        initialScale = 0.8f
                    ) + fadeIn()
                }

                NavAnimType.Elevate -> {
                    scaleIn(
                        initialScale = 0.85f,
                        animationSpec = spring(Spring.DampingRatioLowBouncy)
                    ) + fadeIn()
                }

                NavAnimType.Horizontal -> slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    tween(500)
                )

                NavAnimType.Vertical -> slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Up,
                    tween(500)
                )

                NavAnimType.Fade -> fadeIn(tween(500))
                NavAnimType.Scale -> scaleIn(initialScale = 0.8f) + fadeIn()
                NavAnimType.None -> EnterTransition.None
            }
        },
        exitTransition = {
            when (animType) {
                NavAnimType.SlideAndFade -> {
                    slideOutHorizontally(
                        targetOffsetX = { -it / 3 },
                        animationSpec = tween(600)
                    ) + fadeOut(tween(600))
                }

                NavAnimType.Expand -> {
                    shrinkOut(
                        shrinkTowards = Alignment.Center,
                        animationSpec = tween(500)
                    ) + scaleOut(targetScale = 0.8f) + fadeOut()
                }

                NavAnimType.Elevate -> {
                    scaleOut(targetScale = 1.15f, animationSpec = tween(500)) + fadeOut()
                }

                NavAnimType.Horizontal -> slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    tween(500)
                )

                NavAnimType.Vertical -> slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Down,
                    tween(500)
                )

                NavAnimType.None -> ExitTransition.None
                else -> fadeOut(tween(500))
            }
        },
        content = { content(it) }
    )
}

enum class NavAnimType {
    Horizontal, Vertical, Fade, Scale, None,
    SlideAndFade,
    Expand,
    Elevate
}

