package com.ourpath.learn.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.ourpath.learn.ui.screens.ListScreen
import com.ourpath.learn.util.Constants


fun NavGraphBuilder.taskComposable(
    navigateToListscreen:(Action)-> Unit,
) {
    composable(
        route = Constants.TASK_SCREEN,
        arguments = listOf(navArgument(Constants.TASK_ARGUMENT_KEY) {
            type = NavType.IntType
        }),
        content = { backStackEntry ->

        }
    )
}