package com.ourpath.learn.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ourpath.learn.R
import com.ourpath.learn.components.PriorityDropDown
import com.ourpath.learn.data.model.Priority

@Composable
fun TaskContent(
    paddingValues: PaddingValues,
    title: String,
    onTitleChange: (String) -> Unit,
    description: String,
    onDescriptionChange: (String) -> Unit,
    priority: Priority,
    onPriorityChange: (Priority) -> Unit,
) {
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .background(MaterialTheme.colorScheme.background)
        .padding(12.dp)) {
        OutlinedTextField(modifier = Modifier.fillMaxWidth(), value = title,
            onValueChange = { onTitleChange(it) },
            label = { Text(text = stringResource(R.string.title)) },
            textStyle = MaterialTheme.typography.bodySmall,
            singleLine = true,
            )

        VerticalDivider(modifier = Modifier.height(8.dp), color = MaterialTheme.colorScheme.background)
        PriorityDropDown(priority = priority, onPriorityClicked = onPriorityChange)

        OutlinedTextField(modifier = Modifier.fillMaxSize(),
            value = description,
            onValueChange = { onDescriptionChange(it) },
            label = { Text(text = stringResource(R.string.description)) },
            textStyle = MaterialTheme.typography.bodySmall)

    }
}

@Composable
@Preview
fun TaskContentPreview() {
    TaskContent(PaddingValues(1.dp),
        "",
        {},
        "",
        {},
        Priority.HIGH
    ) {}
}