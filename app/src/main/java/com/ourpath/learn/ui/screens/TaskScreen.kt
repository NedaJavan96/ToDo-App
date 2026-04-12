package com.ourpath.learn.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ourpath.learn.data.model.ToDoTask
import com.ourpath.learn.navigation.Action

@Composable
fun TaskScreen(selectedTask: ToDoTask?, navigateToListScreen: (Action) -> Unit) {
    Scaffold(topBar = { TaskAppbar(selectedTask, navigateToListScreen) },
        content = { paddingValues -> Content(paddingValues) })
}

@Composable
fun Content(paddingValues: PaddingValues) {
    Text(text = "Hello", Modifier.padding(paddingValues))
}