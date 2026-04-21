package com.ourpath.learn.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ourpath.learn.data.model.Priority
import com.ourpath.learn.data.model.ToDoTask
import com.ourpath.learn.util.RequestState
import com.ourpath.learn.util.SearchAppbarState

@Composable
fun ListContent(
    allTasks: RequestState<List<ToDoTask>>,
    searchTasks: RequestState<List<ToDoTask>>,
    sortState: RequestState<Priority>,
    lowPriorityTasks: List<ToDoTask>,
    highPriorityTasks: List<ToDoTask>,
    navigateToTaskScreen: (taskId: Int) -> Unit,
    searchAppbarState: SearchAppbarState,
    paddingValues: PaddingValues,
) {
    Surface(Modifier.padding(paddingValues)) {
        if (sortState is RequestState.Success) {
            when {
                searchAppbarState == SearchAppbarState.TRIGGERED -> {
                    if (searchTasks is RequestState.Success) {
                        HandleListContent(searchTasks.data, navigateToTaskScreen)
                    }
                }

                sortState.data == Priority.NONE -> {
                    if (allTasks is RequestState.Success) {
                        HandleListContent(allTasks.data, navigateToTaskScreen)
                    }
                }

                sortState.data == Priority.LOW -> {
                    if (allTasks is RequestState.Success) {
                        HandleListContent(lowPriorityTasks, navigateToTaskScreen)
                    }
                }

                sortState.data == Priority.HIGH -> {
                    if (allTasks is RequestState.Success) {
                        HandleListContent(highPriorityTasks, navigateToTaskScreen)
                    }
                }
            }
        }
    }
}

@Composable
fun HandleListContent(
    tasks: List<ToDoTask>,
    navigateToTaskScreen: (taskId: Int) -> Unit,
) {
    if (tasks.isEmpty()) {
        EmptyContent()
    } else {
        DisplayTasks(tasks, navigateToTaskScreen)
    }

}

@Composable
fun DisplayTasks(
    tasks: List<ToDoTask>,
    navigateToTaskScreen: (taskId: Int) -> Unit,
) {
    LazyColumn() {
        items(items = tasks, key = { task -> task.id }) { task ->
            TaskItem(todoTask = task, navigateToTaskScreen)
        }
    }
}

@Composable
fun TaskItem(
    todoTask: ToDoTask,
    navigateToTaskScreen: (taskId: Int) -> Unit,
) {
    Surface(modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.background,
        shape = RectangleShape,
        shadowElevation = 2.dp,
        onClick = {
            navigateToTaskScreen(todoTask.id)
        }) {
        Column(modifier = Modifier
            .padding(all = 12.dp)
            .fillMaxWidth()
        ) {
            Row {
                Text(text = todoTask.title,
                    modifier = Modifier.weight(8f),
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1)
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f), contentAlignment = Alignment.TopEnd) {
                    androidx.compose.foundation.Canvas(modifier = Modifier
                        .width(10.dp)
                        .height(10.dp)) {
                        drawCircle(color = todoTask.priority.color)
                    }
                }
            }
            Text(modifier = Modifier.fillMaxWidth(),
                text = todoTask.description,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
@Preview
fun TaskItemPreview() {
    TaskItem(
        todoTask = ToDoTask(id = 0, title = "Title", description = "some random text", priority = Priority.HIGH)) { }
}


