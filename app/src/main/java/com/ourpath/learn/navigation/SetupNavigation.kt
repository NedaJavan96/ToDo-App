package com.ourpath.learn.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.ourpath.learn.ui.viewmodels.SharedViewmodel
import com.ourpath.learn.util.Constants

@Composable
fun SetupNavigation(navHostController: NavHostController, sharedViewmodel: SharedViewmodel) {

    val screens = remember(navHostController) {
        Screens(navHostController)
    }

    NavHost(
        navHostController,
        Constants.SPLASH_SCREEN
    ) {
        splashComposable (navigateToListScreen = screens.splash)
        listComposable(navigateToTaskScreen = screens.task, sharedViewmodel)
        taskComposable(navigateToListScreen = screens.list, sharedViewmodel = sharedViewmodel)

    }
}