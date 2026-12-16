package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.component.TodoRow

@Composable
fun TodoListScreen(tasks: List<TodoItem>, open: (Int) -> Unit, toggle: (Int) -> Unit) {
    LazyColumn {
        item { Text("Мои задачи", Modifier.padding(16.dp), style = MaterialTheme.typography.headlineMedium) }
        items(tasks, key = { it.id }) { task ->
            TodoRow(task, { open(task.id) }, { toggle(task.id) })
        }
    }
}