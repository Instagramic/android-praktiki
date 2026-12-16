package ru.study.lifecycle

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*

class CounterViewModel : ViewModel() {
    var count by mutableIntStateOf(0)
        private set
    fun increment() { count++ }
}

class MainActivity : ComponentActivity() {
    companion object { private const val TAG = "PracticeLifecycle" }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        setContent {
            MaterialTheme {
                val size = calculateWindowSizeClass(this).widthSizeClass
                val counter: CounterViewModel = viewModel()
                val nav = rememberNavController()
                Scaffold { padding ->
                    NavHost(nav, startDestination = "Home", modifier = Modifier.padding(padding)) {
                        composable("Home") { Home(size, counter) { nav.navigate("Details") } }
                        composable("Details") {
                            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                Details(counter.count)
                                Button(onClick = { nav.popBackStack() }) { Text("Назад") }
                            }
                        }
                    }
                }
            }
        }
    }
    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { super.onPause(); Log.d(TAG, "onPause") }
    override fun onStop() { super.onStop(); Log.d(TAG, "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy") }
}

@Composable
private fun Home(width: WindowWidthSizeClass, counter: CounterViewModel, openDetails: () -> Unit) {
    val controls: @Composable () -> Unit = {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Счётчик", style = MaterialTheme.typography.headlineMedium)
            Text("Значение: ${counter.count}", style = MaterialTheme.typography.titleLarge)
            Button(onClick = counter::increment) { Text("Увеличить") }
            OutlinedButton(onClick = openDetails) { Text("Подробнее") }
        }
    }
    when (width) {
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded ->
            Row(Modifier.fillMaxWidth().padding(20.dp), horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                Box(Modifier.weight(1f)) { controls() }
                Box(Modifier.weight(1f)) { Details(counter.count) }
            }
        else -> Column(Modifier.padding(20.dp)) { controls() }
    }
}

@Composable
private fun Details(count: Int) {
    Card {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("О счётчике", style = MaterialTheme.typography.titleLarge)
            Text("Нажатий: $count")
            Text("Значение хранится в ViewModel и сохраняется при повороте экрана.")
        }
    }
}