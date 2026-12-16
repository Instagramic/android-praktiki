package com.example.todolist

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.repository.LocalTodoRepository
import com.example.todolist.domain.usecase.*
import org.junit.Assert.*
import org.junit.Test

class TodoUseCaseTest {
    private val repository = LocalTodoRepository((1..3).map { TodoItemDto(it, "Задача $it", "", false) })
    private val getTodos = GetTodosUseCase(repository)

    @Test fun returnsThreeTasks() {
        assertEquals(listOf(1, 2, 3), getTodos().map { it.id })
    }

    @Test fun togglesOnlySelectedTask() {
        val toggle = ToggleTodoUseCase(repository)
        toggle(2)
        assertEquals(listOf(false, true, false), getTodos().map { it.isCompleted })
        toggle(2)
        assertFalse(getTodos()[1].isCompleted)
    }
}