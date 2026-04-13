package com.ourpath.learn.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.ourpath.learn.R
import com.ourpath.learn.ui.viewmodels.SharedViewmodel

@Composable
fun ListScreen(
    navigateToTaskScreen: (taskId: Int) -> Unit,
    sharedViewmodel: SharedViewmodel,
) {
    LaunchedEffect(key1 = true) {
        sharedViewmodel.getAllTasks()
    }

    val allTasks by sharedViewmodel.allTasks.collectAsState()
    val action by sharedViewmodel.action

    sharedViewmodel.handleDatabaseActions(action)

    Scaffold(
        topBar = {
            ListAppBar(sharedViewmodel, sharedViewmodel.searchAppbarState.value, sharedViewmodel.searchTextState.value)
        },
        content = { paddingValues -> ListContent(tasks = allTasks, navigateToTaskScreen, paddingValues) },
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

//@Composable
//@Preview
//private fun ListScreenPreview() {
//    ListScreen(navigateToTaskscreen = {}, )
//}