package com.ourpath.learn.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.ourpath.learn.ui.screens.splash.SplashScreen
import com.ourpath.learn.util.Constants

fun NavGraphBuilder.splashComposable(
    navigateToListScreen: () -> Unit,
) {
    composable(
        route = Constants.SPLASH_SCREEN,
        content = { _ ->
            SplashScreen(navigateToListScreen)
        }
    )
}