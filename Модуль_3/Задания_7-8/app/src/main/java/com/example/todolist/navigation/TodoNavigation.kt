package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.*
import androidx.navigation.compose.*
import com.example.todolist.presentation.ui.screen.*
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun TodoNavigation(model: TodoViewModel) {
    val nav = rememberNavController()
    NavHost(nav, startDestination = "list") {
        composable("list") { TodoListScreen(model.tasks, { nav.navigate("detail/$it") }, model::toggle) }
        composable("detail/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) { entry ->
            val task = model.tasks.first { it.id == entry.arguments?.getInt("id") }
            TodoDetailScreen(task) { nav.popBackStack() }
        }
    }
}