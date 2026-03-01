package com.application.fakeapi.presentation.todo.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.application.fakeapi.presentation.todo.viewmodel.TodoViewModel

@Composable
fun TodoScreen(
    viewModel: TodoViewModel = viewModel(),
    modifier: Modifier = Modifier  // 👈 add this
) {
    val todos = viewModel.todos
    val isLoading = viewModel.isLoading

    if (isLoading) {
        Box(
            modifier = modifier.fillMaxSize(),  // 👈 use modifier here
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize().padding(16.dp)  // 👈 and here
        ) {
            items(
                items = todos,
                key = { todo -> todo.id }  // 👈 unique key for each item
            ) { todo ->
//            items(todos) { todo ->
                TodoItem(todo)
            }
        }
    }
}