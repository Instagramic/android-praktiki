package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(task: TodoItem, back: () -> Unit) {
    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(task.title, style = MaterialTheme.typography.headlineMedium)
        Text(task.description)
        Text(if (task.isCompleted) "Выполнена" else "В работе")
        Button(onClick = back) { Text("Назад") }
    }
}