package com.ourpath.learn.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.ourpath.learn.ui.screens.ListScreen
import com.ourpath.learn.util.Constants


fun NavGraphBuilder.listComposable(
    navigateToTaskscreen:(Int)-> Unit,
) {
    composable(
        route = Constants.LIST_SCREEN,
        arguments = listOf(
            navArgument(Constants.LIST_ARGUMENT_KEY) {
                type = NavType.StringType
                defaultValue = Action.NO_ACTION.name
            }
        ) ,
        // Define the content lambda for this route
        content = { backStackEntry ->
                      ListScreen(
                navigateToTaskscreen = navigateToTaskscreen,
            )
        }
    )
}