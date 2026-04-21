package com.ourpath.learn.navigation

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.ourpath.learn.ui.screens.TaskScreen
import com.ourpath.learn.ui.viewmodels.SharedViewmodel
import com.ourpath.learn.util.Constants


fun NavGraphBuilder.taskComposable(
    sharedViewmodel: SharedViewmodel,
    navigateToListScreen: (Action) -> Unit,
) {
    composable(
        route = Constants.TASK_SCREEN,
        arguments = listOf(navArgument(Constants.TASK_ARGUMENT_KEY) {
            type = NavType.IntType
        }),
        content = { backStackEntry ->
            val taskId = backStackEntry.arguments!!.getInt(Constants.TASK_ARGUMENT_KEY)
            LaunchedEffect(taskId) {
                sharedViewmodel.getSelectedTask(taskId)
            }
            val selectedTask by sharedViewmodel.selectedTask.collectAsState()
            LaunchedEffect(key1 = selectedTask) {
                if (selectedTask != null || taskId == -1) {
                    sharedViewmodel.updateTaskFields(selectedTask)
                }
            }
            TaskScreen(selectedTask, sharedViewmodel, navigateToListScreen)
        }
    )
}