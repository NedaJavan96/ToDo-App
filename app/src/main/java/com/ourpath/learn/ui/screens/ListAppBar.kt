package com.ourpath.learn.ui.screens

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ourpath.learn.R
import com.ourpath.learn.components.DisplayAlertDialog
import com.ourpath.learn.components.PriorityItem
import com.ourpath.learn.data.model.Priority
import com.ourpath.learn.data.model.ToDoTask
import com.ourpath.learn.navigation.Action
import com.ourpath.learn.ui.theme.Typography
import com.ourpath.learn.ui.viewmodels.SharedViewmodel
import com.ourpath.learn.util.SearchAppbarState
import com.ourpath.learn.util.TrailingIconState

@Composable
fun ListAppBar(
    sharedViewmodel: SharedViewmodel,
    searchAppbarState: SearchAppbarState,
    searchTextState: String,
) {
    when (searchAppbarState) {
        SearchAppbarState.CLOSED -> {
            DefaultAppBar(onSearchClicked = { sharedViewmodel.searchAppbarState.value = SearchAppbarState.OPENED },
                onSortClicked = { sharedViewmodel.persistSortingState(it) }, onDeleteClicked = {
                    sharedViewmodel.action.value = Action.DELETE_ALL
                })
        }

        else -> {
            SearchAppBar(onClosedClicked = {
                sharedViewmodel.searchAppbarState.value = SearchAppbarState.CLOSED
                sharedViewmodel.searchTextState.value = ""
            }, onSearchClicked = { sharedViewmodel.getSearchedTasks(it) }, text = searchTextState,
                onTextChanged = { sharedViewmodel.searchTextState.value = it })
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DefaultAppBar(
    onSearchClicked: () -> Unit,
    onSortClicked: (Priority) -> Unit,
    onDeleteClicked: () -> Unit,
) {
    TopAppBar(title = {
        Text(text = stringResource(R.string.tasks))
    },
        colors = TopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            scrolledContainerColor = Color.White,
            navigationIconContentColor = Color.White,
            titleContentColor = Color.White,
            actionIconContentColor = Color.White,
        ),
        actions = {
            ListAppBarActions(
                onSearchClicked,
                onSortClicked,
                onDeleteClicked
            )
        }
    )
}

@Composable
fun ListAppBarActions(
    onSearchClicked: () -> Unit,
    onSortClicked: (Priority) -> Unit,
    onDeleteClicked: () -> Unit,
) {

    var openDialog by remember { mutableStateOf(false) }

    DisplayAlertDialog(
        title = "Remove all tasks",
        message = "Are you sure you want to remove all tasks?",
        openDialog = openDialog,
        closeDialog = { openDialog = false },
        onYesClicked = { onDeleteClicked() }
    )

    SearchAction(onSearchClicked)
    SortAction(onSortClicked)
    DeleteAction({ openDialog = true })
}

@Composable
fun SearchAction(onSearchClicked: () -> Unit) {
    IconButton(onClick = onSearchClicked) {
        Icon(imageVector = Icons.Filled.Search,
            contentDescription = stringResource(R.string.search_tasks),
            tint = Color.White)
    }
}

@Composable
fun SortAction(onSortClicked: (Priority) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    IconButton(onClick = { expanded = true }) {
        Icon(painter = painterResource(R.drawable.ic_filter),
            contentDescription = stringResource(R.string.sort_tasks),
            tint = Color.White)

        DropdownMenu(expanded = expanded,
            onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = { PriorityItem(Priority.LOW) },
                onClick = {
                    expanded = false
                    onSortClicked(Priority.LOW)
                }
            )
            DropdownMenuItem(
                text = { PriorityItem(Priority.HIGH) },
                onClick = {
                    expanded = false
                    onSortClicked(Priority.HIGH)
                }
            )

            DropdownMenuItem(
                text = { PriorityItem(Priority.NONE) },
                onClick = {
                    expanded = false
                    onSortClicked(Priority.NONE)
                }
            )
        }
    }
}

@Composable
fun DeleteAction(onDeleteClicked: () -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    IconButton(onClick = { expanded = true }) {
        Icon(imageVector = Icons.Filled.MoreVert,
            contentDescription = stringResource(R.string.delete_all_action),
            tint = Color.White)

        DropdownMenu(expanded = expanded,
            onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = {
                    Text(modifier = Modifier.padding(start = 12.dp), text = stringResource(R.string.delete_all_action),
                        style = Typography.titleSmall)
                },
                onClick = {
                    expanded = false
                    onDeleteClicked()
                }
            )
        }
    }
}

@Composable
fun SearchAppBar(
    text: String,
    onTextChanged: (String) -> Unit,
    onClosedClicked: () -> Unit,
    onSearchClicked: (String) -> Unit,
) {
    var trailingIconState by remember { mutableStateOf(TrailingIconState.READY_TO_DELETE) }
    Surface(modifier = Modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .height(56.dp),
        shadowElevation = 4.dp,
        color = MaterialTheme.colorScheme.primary) {
        TextField(
            value = text,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                cursorColor = Color.White,
                unfocusedIndicatorColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
            ),
            modifier = Modifier.fillMaxWidth(),
            onValueChange = { onTextChanged(it) },
            placeholder = {
                Text(modifier = Modifier.alpha(0.3f), text = stringResource(R.string.search), color = Color.White)
            },
            textStyle = TextStyle(color = Color.White, fontSize = MaterialTheme.typography.titleSmall.fontSize),
            singleLine = true,
            leadingIcon = {
                IconButton(modifier = Modifier.alpha(0.3f), onClick = {}) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = stringResource(R.string.search_icon),
                        tint = Color.White
                    )
                }
            },
            trailingIcon = {
                IconButton(onClick = {
                    when (trailingIconState) {
                        TrailingIconState.READY_TO_DELETE -> {
                            onTextChanged("")
                            trailingIconState = TrailingIconState.READY_TO_CLOSE
                        }

                        else -> {
                            if (text.isNotEmpty()) {
                                onTextChanged("")
                            } else {
                                onClosedClicked()
                                trailingIconState = TrailingIconState.READY_TO_DELETE
                            }
                        }
                    }
                }) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(R.string.close_icon),
                        tint = Color.White
                    )
                }
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = {
                onSearchClicked(text)
            }),
        )
    }
}

@Composable
@Preview
private fun PreviewDefaultAppBarPreview() {
    DefaultAppBar(onSearchClicked = {}, onSortClicked = {}, onDeleteClicked = {})
}


@Composable
@Preview
private fun PreviewSearchAppBarPreview() {
    SearchAppBar(text = "",
        onSearchClicked = {},
        onTextChanged = {},
        onClosedClicked = {})
}