package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class TodoUiTest {
    @get:Rule val ui = createAndroidComposeRule<MainActivity>()

    @Test fun showsThreeJsonTasks() {
        listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android").forEach {
            ui.onNodeWithText(it).assertIsDisplayed()
        }
    }
    @Test fun checkboxChangesStatus() {
        val checkbox = ui.onNodeWithTag("check-1")
        checkbox.assertIsOff().performClick().assertIsOn()
        ui.onNodeWithText("Купить молоко").performClick()
        ui.onNodeWithText("Выполнена").assertIsDisplayed()
    }
    @Test fun opensDetailsAndReturns() {
        ui.onNodeWithText("Позвонить маме").performClick()
        ui.onNodeWithText("Спросить про выходные").assertIsDisplayed()
        ui.onNodeWithText("Назад").performClick()
        ui.onNodeWithText("Мои задачи").assertIsDisplayed()
    }
}