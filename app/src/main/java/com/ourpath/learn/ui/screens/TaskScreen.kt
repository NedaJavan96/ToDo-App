package com.ourpath.learn.ui.screens

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import com.ourpath.learn.data.model.Priority
import com.ourpath.learn.data.model.ToDoTask
import com.ourpath.learn.navigation.Action

@Composable
fun TaskScreen(selectedTask: ToDoTask?, navigateToListScreen: (Action) -> Unit) {
    Scaffold(topBar = { TaskAppbar(selectedTask, navigateToListScreen) },
        content = { paddingValues ->
            TaskContent(paddingValues, "",
                {},
                "",
                {},
                Priority.HIGH,
                {})
        })
}
