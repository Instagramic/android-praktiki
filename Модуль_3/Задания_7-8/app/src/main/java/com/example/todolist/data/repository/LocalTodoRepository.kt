package com.example.todolist.data.repository

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository

class LocalTodoRepository(rows: List<TodoItemDto>) : TodoRepository {
    private var tasks = rows.map { TodoItem(it.id, it.title, it.description, it.isCompleted) }
    override fun getTodos() = tasks
    override fun toggleTodo(id: Int) {
        tasks = tasks.map { if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it }
    }
}