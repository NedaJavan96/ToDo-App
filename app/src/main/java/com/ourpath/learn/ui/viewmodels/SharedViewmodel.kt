package com.ourpath.learn.ui.viewmodels

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ourpath.learn.data.model.ToDoTask
import com.ourpath.learn.data.repository.TodoRepository
import com.ourpath.learn.util.SearchAppbarState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SharedViewmodel @Inject constructor(private val todoRepository: TodoRepository) : ViewModel() {

    val searchAppbarState: MutableState<SearchAppbarState> = mutableStateOf(SearchAppbarState.CLOSED)

    val searchTextState: MutableState<String> = mutableStateOf("")
    private val _allTasks =
        MutableStateFlow<List<ToDoTask>>(emptyList())

    val allTasks: StateFlow<List<ToDoTask>> = _allTasks

    fun getAllTasks() {
        viewModelScope.launch {
            todoRepository.getAllTasks.collect {
                _allTasks.value = it
            }
        }
    }

}