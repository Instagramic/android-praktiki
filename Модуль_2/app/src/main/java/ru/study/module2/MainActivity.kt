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

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Column(Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Hello(if (BuildConfig.WITH_NAME) "Филипп" else null)
                    TextSamples()
                    var clicks by rememberSaveable { mutableIntStateOf(0) }
                    Button(onClick = { clicks++ }, modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp), border = BorderStroke(2.dp, Color.Gray),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray, contentColor = Color.Black)) {
                        Text(if (clicks == 0) "Нажми на меня" else "Нажатий: $clicks")
                    }
                    Box(Modifier.fillMaxWidth().height(100.dp).background(Color.LightGray).padding(vertical = 16.dp),
                        contentAlignment = Alignment.Center) {
                        Box(Modifier.fillMaxHeight().aspectRatio(1f).background(Color(0xFFFF5722), CircleShape),
                            contentAlignment = Alignment.Center) { Text("ФТ") }
                    }
                    CornerCircle()
                    StretchedCircle()
                    Contacts()
                    WaterTracker()
                    ShoppingCart()
                }
            }
        }
    }
}

@Composable
fun Hello(name: String?) { Text(name?.let { "Привет, $it!" } ?: "Имя не задано") }

@Preview(name="portrait", device="spec:width=360dp,height=640dp,dpi=320", showSystemUi=true)
@Preview(name="landscape", device="spec:width=640dp,height=360dp,dpi=320", showSystemUi=true)
@Preview(name="round", device="spec:width=200dp,height=200dp,dpi=240,isRound=true", showSystemUi=true,
    showBackground=true, backgroundColor=0xFFFFFF00)
@Composable
fun HelloPreview() { Hello("Филипп") }

@Preview(showBackground=true)
@Composable
fun TextSamples() {
    val text = stringResource(R.string.description)
    Column {
        Text(text, Modifier.fillMaxWidth(), color=Color.Green, fontSize=16.sp, fontStyle=FontStyle.Italic, textAlign=TextAlign.Center)
        Text(text, maxLines=1, overflow=TextOverflow.Ellipsis)
        Text(text, Modifier.background(Color.Green), color=Color.Black, fontSize=24.sp,
            textDecoration=TextDecoration.Underline, style=TextStyle(textIndent=TextIndent(firstLine=48.sp)))
    }
}
