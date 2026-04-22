package com.ourpath.learn.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ourpath.learn.data.model.Priority
import com.ourpath.learn.data.model.ToDoTask
import com.ourpath.learn.navigation.Action
import com.ourpath.learn.ui.theme.HighPriority
import com.ourpath.learn.util.RequestState
import com.ourpath.learn.util.SearchAppbarState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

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
    onSwipToDelete: (Action, ToDoTask) -> Unit,
) {
    Surface(Modifier.padding(paddingValues)) {
        if (sortState is RequestState.Success) {
            when {
                searchAppbarState == SearchAppbarState.TRIGGERED -> {
                    if (searchTasks is RequestState.Success) {
                        HandleListContent(searchTasks.data, onSwipToDelete, navigateToTaskScreen)
                    }
                }

                sortState.data == Priority.NONE -> {
                    if (allTasks is RequestState.Success) {
                        HandleListContent(allTasks.data, onSwipToDelete, navigateToTaskScreen)
                    }
                }

                sortState.data == Priority.LOW -> {
                    if (allTasks is RequestState.Success) {
                        HandleListContent(lowPriorityTasks, onSwipToDelete, navigateToTaskScreen)
                    }
                }

                sortState.data == Priority.HIGH -> {
                    if (allTasks is RequestState.Success) {
                        HandleListContent(highPriorityTasks, onSwipToDelete, navigateToTaskScreen)
                    }
                }
            }
        }
    }
}

@Composable
fun HandleListContent(
    tasks: List<ToDoTask>,
    onSwipToDelete: (Action, ToDoTask) -> Unit,
    navigateToTaskScreen: (taskId: Int) -> Unit,
) {
    if (tasks.isEmpty()) {
        EmptyContent()
    } else {
        DisplayTasks(tasks, onSwipToDelete, navigateToTaskScreen)
    }

}

@Composable
fun DisplayTasks(
    tasks: List<ToDoTask>,
    onSwipToDelete: (Action, ToDoTask) -> Unit,
    navigateToTaskScreen: (taskId: Int) -> Unit,
) {
    LazyColumn() {
        items(items = tasks, key = { task -> task.id }) { task ->
            val dismissBoxState = rememberSwipeToDismissBoxState()
            val degrees by animateFloatAsState(
                if (dismissBoxState.targetValue != SwipeToDismissBoxValue.Settled) 0f else -45f)

            val dismissDirection = dismissBoxState.dismissDirection
            val isDismissed = dismissBoxState.targetValue == SwipeToDismissBoxValue.Settled
            if (!isDismissed && dismissDirection == SwipeToDismissBoxValue.EndToStart) {
                val scop = rememberCoroutineScope()
                scop.launch {
                    delay(300)
                    onSwipToDelete(Action.DELETE, task)
                }
            }

            var itemAppeared by remember { mutableStateOf(false) }
            LaunchedEffect(true) {
                itemAppeared = true
            }
            AnimatedVisibility(
                visible = itemAppeared && isDismissed,
                enter = expandVertically(animationSpec = tween(durationMillis = 300)),
                exit = shrinkVertically(animationSpec = tween(durationMillis = 300))
            ) {
                SwipeToDismissBox(dismissBoxState, enableDismissFromEndToStart = true,
                    content = {
                        TaskItem(todoTask = task, navigateToTaskScreen)
                    },
                    backgroundContent = { RedBackground(degrees) })
            }
        }
    }
}

@Composable
fun RedBackground(degrees: Float) {
    Box(modifier = Modifier
        .fillMaxSize()
        .background(HighPriority)
        .padding(12.dp),
        contentAlignment = Alignment.CenterEnd) {
        Icon(
            modifier = Modifier.rotate(degrees),
            imageVector = Icons.Filled.Delete,
            contentDescription = "delete",
            tint = androidx.compose.ui.graphics.Color.White
        )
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
                    Canvas(modifier = Modifier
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

@Composable
@Preview
private fun RedBackgroundPreview() {
    Column(modifier = Modifier.height(100.dp)) {
        RedBackground(0f)
    }
}


