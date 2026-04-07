package com.ourpath.learn.ui.screens

import android.R.attr.y
import androidx.compose.foundation.background
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ListAppBar() {
    DefaultAppBar()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DefaultAppBar() {
    TopAppBar(title = {
        Text(text = "tasks")
    },
        colors = TopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            scrolledContainerColor = Color.White,
            navigationIconContentColor = Color.White,
            titleContentColor = Color.White,
            actionIconContentColor = Color.White,
        ),
    )
}

@Composable
@Preview
private fun PreviewDefaultAppBarPreview() {
    DefaultAppBar()
}