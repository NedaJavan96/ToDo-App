package com.ourpath.learn.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost

@Composable
fun SetupNavigation(navHostController: NavHostController) {

    val screens = remember(navHostController) {
        Screens(navHostController)
    }

    NavHost(
        navHostController,
        "list/{action}"
    ) {
        listComposable(navigateToTaskscreen = screens.task)
        taskComposable(navigateToListscreen = screens.list)

    }
}