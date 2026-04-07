package com.ourpath.learn.ui.screens

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ListScreen(
    navigateToTaskscreen: (Int) -> Unit,
) {
    Scaffold(floatingActionButton = {
        ListFab (navigateToTaskscreen)
    },
        content = {})
}


@Composable
fun ListFab(
    navigateToTaskscreen: (Int) -> Unit,
) {
    FloatingActionButton(onClick = {
        navigateToTaskscreen(-1)
    }) {
        Icon(imageVector = Icons.Filled.Add,
            contentDescription = "Add Button")
    }
}

@Composable
@Preview
private fun ListScreenPreview() {
    ListScreen(navigateToTaskscreen = {})
}