package com.ourpath.learn.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.ourpath.learn.R
import com.ourpath.learn.navigation.Action
import com.ourpath.learn.ui.viewmodels.SharedViewmodel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    navigateToTaskScreen: (taskId: Int) -> Unit,
    sharedViewmodel: SharedViewmodel,
) {
    LaunchedEffect(key1 = true) {
        sharedViewmodel.getAllTasks()
        sharedViewmodel.getSortState()
    }

    val allTasks by sharedViewmodel.allTasks.collectAsState()
    val searchTasks by sharedViewmodel.searchTasks.collectAsState()
    val sortState by sharedViewmodel.sortState.collectAsState()
    val lowPriorityTasks by sharedViewmodel.lowPriorityTasks.collectAsState()
    val highPriorityTasks by sharedViewmodel.highPriorityTasks.collectAsState()


    val action by sharedViewmodel.action
    val searchAppbarState by sharedViewmodel.searchAppbarState
    val snackBarHostState = remember { SnackbarHostState() }

    DispalySnackBar(snackBarHostState,
        { sharedViewmodel.handleDatabaseActions(action = action) },
        taskTile = sharedViewmodel.title.value, action, {
            sharedViewmodel.action.value = it
        })
    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackBarHostState) },
        topBar = {
            ListAppBar(sharedViewmodel, searchAppbarState, sharedViewmodel.searchTextState.value)
        },
        content = { paddingValues ->
            ListContent(allTasks = allTasks, searchTasks, sortState, lowPriorityTasks, highPriorityTasks,
                navigateToTaskScreen, searchAppbarState, paddingValues, { action, task ->
                    sharedViewmodel.action.value = action
                    sharedViewmodel.updateTaskFields(task)
                })
        },
        floatingActionButton = {
            ListFab(navigateToTaskScreen)
        },
    )
}

@Composable
fun ListFab(
    navigateToTaskscreen: (taskId: Int) -> Unit,
) {
    FloatingActionButton(onClick = {
        navigateToTaskscreen(-1)
    }) {
        Icon(imageVector = Icons.Filled.Add,
            contentDescription = stringResource(R.string.add_button),
            tint = Color.Red)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DispalySnackBar(
    snackBarHostState: SnackbarHostState,
    handleDatabaseAction: () -> Unit,
    taskTile: String,
    action: Action,
    onUndoClicked: (Action) -> Unit,
) {
    handleDatabaseAction()
    val scope = rememberCoroutineScope()
    LaunchedEffect(key1 = action) {
        if (action != Action.NO_ACTION) {
            scope.launch {
                val snackBarResult = snackBarHostState.showSnackbar(
                    message = setMessage(action, taskTile),
                    actionLabel = setActionLabel(action)
                )
                undoDeletedTask(
                    action,
                    snackBarResult,
                    onUndoClicked
                )
            }
        }
    }
}

private fun setMessage(action: Action, taskTitle: String): String {
    return when (action) {
        Action.DELETE_ALL -> "All tasks deleted"
        else -> "${action.name}: $taskTitle"
    }
}

private fun setActionLabel(action: Action): String {
    return if (action.name == "DELETE") {
        "UNDO"
    } else {
        "OK"
    }
}

private fun undoDeletedTask(
    action: Action,
    snackbarResult: SnackbarResult,
    onUndoClicked: (Action) -> Unit,
) {
    if (snackbarResult == SnackbarResult.ActionPerformed
        && action == Action.DELETE) {
        onUndoClicked(Action.UNDO)
    }
}