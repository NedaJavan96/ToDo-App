package com.ourpath.learn.ui.screens

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import com.ourpath.learn.data.model.Priority
import com.ourpath.learn.data.model.ToDoTask
import com.ourpath.learn.navigation.Action
import com.ourpath.learn.ui.viewmodels.SharedViewmodel

@Composable
fun TaskScreen(selectedTask: ToDoTask?, sharedViewmodel: SharedViewmodel, navigateToListScreen: (Action) -> Unit) {
    val title: String by sharedViewmodel.title
    val description: String by sharedViewmodel.description
    val priority: Priority by sharedViewmodel.priority
    Scaffold(topBar = { TaskAppbar(selectedTask, navigateToListScreen) },
        content = { paddingValues ->
            TaskContent(paddingValues, title,
                { sharedViewmodel.title.value = it },
                description,
                { sharedViewmodel.description.value = it },
                priority,
                { sharedViewmodel.priority.value = it })
        })
}
