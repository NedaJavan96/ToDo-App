package com.ourpath.learn.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.ourpath.learn.R

@Composable
fun ListScreen(
    navigateToTaskscreen: (taskId:Int) -> Unit,
) {
    Scaffold(
        topBar = { ListAppBar()   },
        content = { paddingValues -> Texting(paddingValues) },
        floatingActionButton = {
            ListFab(navigateToTaskscreen)
        },
    )
}

@Composable
fun Texting(padding: PaddingValues) {

}

@Composable
fun ListFab(
    navigateToTaskscreen: (taskId:Int) -> Unit,
) {
    FloatingActionButton(onClick = {
        navigateToTaskscreen(-1)
    }) {
        Icon(imageVector = Icons.Filled.Add,
            contentDescription = stringResource(R.string.add_button),
            tint = Color.Red)
    }
}

@Composable
@Preview
private fun ListScreenPreview() {
    ListScreen(navigateToTaskscreen = {})
}