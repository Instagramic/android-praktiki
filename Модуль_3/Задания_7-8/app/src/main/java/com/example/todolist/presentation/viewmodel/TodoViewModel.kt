package com.example.todolist.presentation.viewmodel

import android.app.Application
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.LocalTodoRepository
import com.example.todolist.domain.usecase.*

class TodoViewModel(app: Application) : AndroidViewModel(app) {
    private val repository = LocalTodoRepository(TodoJsonDataSource(app.assets).read())
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)
    var tasks by mutableStateOf(getTodos())
        private set
    fun toggle(id: Int) {
        toggleTodo(id)
        tasks = getTodos()
    }
}