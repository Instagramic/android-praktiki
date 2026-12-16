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

@Composable
fun CornerCircle() {
    Box(Modifier.size(240.dp,120.dp).background(Color.Black), contentAlignment=Alignment.TopEnd) {
        Image(painterResource(R.drawable.circle), "Круг")
    }
}

@Composable
fun StretchedCircle() {
    Box(Modifier.size(240.dp,120.dp).background(Color.Blue), contentAlignment=Alignment.Center) {
        Image(painterResource(R.drawable.circle), "Фиолетовый круг", Modifier.fillMaxSize(),
            colorFilter=ColorFilter.tint(Color(0xFF800080)), contentScale=ContentScale.FillBounds)
    }
}

data class Contact(val name: String, val patronymic: String, val surname: String, val phone: String?, val address: String)

@Composable
private fun ContactCard(contact: Contact, centered: Boolean = false) {
    Column(Modifier.fillMaxWidth(), horizontalAlignment = if (centered) Alignment.CenterHorizontally else Alignment.Start) {
        Text("Имя: ${contact.name}")
        Text("Отчество: ${contact.patronymic}")
        Text("Фамилия: ${contact.surname}")
        Text("Мобильный телефон: ${contact.phone ?: "---"}")
        Text("Адрес: ${contact.address}")
    }
}

@Composable
fun Contacts() {
    val contacts = listOf(
        Contact("Евгений", "Андреевич", "Лукашин", "000-00-00", "Пример адреса 1"),
        Contact("Василий", "Егорович", "Кузнецов", null, "Пример адреса 2"),
        Contact("Людмила", "Прокофьевна", "Калугина", "000-00-00", "Пример адреса 3")
    )
    ContactCard(contacts.first())
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        contacts.forEach { contact ->
            Box(Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp)) { ContactCard(contact, true) }
        }
    }
    Row(Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.weight(1f)) { ContactCard(contacts.first(), true) }
        Image(painterResource(R.drawable.circle), "Значок контакта")
    }
}