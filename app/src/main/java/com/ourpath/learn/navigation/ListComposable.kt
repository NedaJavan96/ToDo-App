package com.ourpath.learn.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.ourpath.learn.ui.screens.ListScreen
import com.ourpath.learn.ui.viewmodels.SharedViewmodel
import com.ourpath.learn.util.Constants


fun NavGraphBuilder.listComposable(
    navigateToTaskScreen: (Int) -> Unit,
    sharedViewmodel: SharedViewmodel,
) {
    composable(
        route = Constants.LIST_SCREEN,
        arguments = listOf(
            navArgument(Constants.LIST_ARGUMENT_KEY) {
                type = NavType.StringType
                defaultValue = Action.NO_ACTION.name
            }
        ),
        content = { backStackEntry ->
            val action = backStackEntry.arguments?.getString(Constants.LIST_ARGUMENT_KEY).toAction()
            LaunchedEffect(key1 = action) {
                sharedViewmodel.action.value = action
            }
            ListScreen(
                navigateToTaskScreen = navigateToTaskScreen,
                sharedViewmodel)
        }
    )
}