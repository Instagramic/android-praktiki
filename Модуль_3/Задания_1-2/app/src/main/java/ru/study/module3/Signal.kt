package ru.study.module3

import androidx.annotation.DrawableRes

data class Signal(val title: String, val description: String, @DrawableRes val image: Int)

val signals = listOf(
    Signal("Один", "Кодовое слово «Альфа». Зелёный треугольник.", R.drawable.card_one),
    Signal("Два", "Кодовое слово «Браво». Фиолетовый ромб.", R.drawable.card_two),
    Signal("Три", "Кодовое слово «Чарли». Янтарный квадрат.", R.drawable.card_three),
    Signal("Четыре", "Кодовое слово «Дельта». Зелёный треугольник.", R.drawable.card_one),
    Signal("Пять", "Кодовое слово «Эхо». Фиолетовый ромб.", R.drawable.card_two),
    Signal("Шесть", "Кодовое слово «Фокстрот». Янтарный квадрат.", R.drawable.card_three),
    Signal("Семь", "Кодовое слово «Гольф». Зелёный треугольник.", R.drawable.card_one),
    Signal("Восемь", "Кодовое слово «Отель». Фиолетовый ромб.", R.drawable.card_two),
    Signal("Девять", "Кодовое слово «Индия». Янтарный квадрат.", R.drawable.card_three),
    Signal("Десять", "Кодовое слово «Джульетта». Зелёный треугольник.", R.drawable.card_one)
)
