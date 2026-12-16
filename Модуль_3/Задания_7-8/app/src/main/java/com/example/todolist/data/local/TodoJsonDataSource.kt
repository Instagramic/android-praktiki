package com.example.todolist.data.local

import android.content.res.AssetManager
import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson

class TodoJsonDataSource(private val assets: AssetManager) {
    fun read(): List<TodoItemDto> = assets.open("todos.json").bufferedReader().use {
        Gson().fromJson(it, Array<TodoItemDto>::class.java).toList()
    }
}