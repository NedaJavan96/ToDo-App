package com.ourpath.learn.ui.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import com.ourpath.learn.data.model.Priority
import com.ourpath.learn.data.model.ToDoTask
import com.ourpath.learn.navigation.Action
import com.ourpath.learn.ui.viewmodels.SharedViewmodel

@Composable
fun TaskScreen(selectedTask: ToDoTask?, sharedViewmodel: SharedViewmodel, navigateToListScreen: (Action) -> Unit) {
    val title: String by sharedViewmodel.title
    val description: String by sharedViewmodel.description
    val priority: Priority by sharedViewmodel.priority
    val context = LocalContext.current

    Scaffold(topBar = {
        TaskAppbar(selectedTask, { action ->
            if (action == Action.NO_ACTION) {
                navigateToListScreen(action)
            } else {
                if (sharedViewmodel.validateFields()) {
                    navigateToListScreen(action)
                } else {
                    displayToast(context)
                }
            }
        })
    },
        content = { paddingValues ->
            TaskContent(paddingValues, title,
                { sharedViewmodel.updateTitle(it) },
                description,
                { sharedViewmodel.description.value = it },
                priority,
                { sharedViewmodel.priority.value = it })
        })
}

fun displayToast(context: Context) {
    Toast.makeText(context, "fields empty", Toast.LENGTH_SHORT).show()
}