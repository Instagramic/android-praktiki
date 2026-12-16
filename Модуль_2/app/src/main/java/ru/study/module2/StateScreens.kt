package ru.study.module2

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.*
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import kotlin.random.Random

@Composable
fun WaterTracker() {
    var amount by rememberSaveable { mutableIntStateOf(0) }
    var streak by rememberSaveable { mutableIntStateOf(0) }
    Column {
        Text("Трекер воды", style=MaterialTheme.typography.headlineMedium)
        Text("$amount мл")
        Text("Дней подряд: $streak")
        Button(onClick = { amount += 250 }) { Text("+250 мл") }
        Button(onClick = {
            streak = if (amount >= 1500) streak + 1 else 0
            amount = 0
        }) { Text("Завершить день") }
    }
}

@Composable
fun ShoppingCart() {
    var prices by rememberSaveable { mutableStateOf(intArrayOf(100, 150, 56)) }
    val total = prices.sum()
    val context = LocalContext.current
    Column {
        Text("Корзина", style=MaterialTheme.typography.headlineMedium)
        prices.forEachIndexed { index, price -> Text("Товар #${index + 1} — $price руб.") }
        Text("Товаров на сумму: $total рублей")
        Button(onClick = {
            val next = prices + Random.nextInt(0, 100)
            if (total <= 500 && next.sum() > 500) {
                Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
            }
            prices = next
        }) { Text("Добавить товар") }
        if (prices.isNotEmpty()) {
            Button(onClick = { prices = prices.copyOf(prices.size - 1) }) { Text("Удалить товар") }
        }
    }
}
