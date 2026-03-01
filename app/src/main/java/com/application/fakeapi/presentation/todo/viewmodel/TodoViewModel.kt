package com.application.fakeapi.presentation.todo.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.application.fakeapi.data.Todo
import com.application.fakeapi.data.api.RetrofitInstance
import kotlinx.coroutines.launch

class TodoViewModel : ViewModel() {
    var todos by mutableStateOf<List<Todo>>(emptyList())
        private set
    var isLoading by mutableStateOf(false)
        private set

    init {
        fetchTodos()
    }

    private fun fetchTodos() {
        viewModelScope.launch {
            isLoading = true
            try {
                todos = RetrofitInstance.api.getTodos()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                isLoading = false
            }
        }
    }
}