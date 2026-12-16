package ru.study.module2

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.*

class WaterTrackerTest {
    @get:Rule val ui = createComposeRule()
    @Before fun open() { ui.setContent { WaterTracker() } }

    @Test fun addsWater() {
        ui.onNodeWithText("+250 мл").assertExists().performClick()
        ui.onNodeWithText("250 мл").assertExists()
    }
    @Test fun closesDay() {
        ui.onNodeWithText("+250 мл").performClick()
        ui.onNodeWithText("Завершить день").assertExists().performClick()
        ui.onNodeWithText("0 мл").assertExists()
    }
    @Test fun consecutiveDays() {
        repeat(2) { day ->
            repeat(6) { ui.onNodeWithText("+250 мл").performClick() }
            ui.onNodeWithText("Завершить день").performClick()
            ui.onNodeWithText("Дней подряд: ${day + 1}").assertExists()
        }
        ui.onNodeWithText("Завершить день").performClick()
        ui.onNodeWithText("Дней подряд: 0").assertExists()
    }
}
