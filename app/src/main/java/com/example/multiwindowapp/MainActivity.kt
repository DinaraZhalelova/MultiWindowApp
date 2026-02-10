package com.example.multiwindowapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.multiwindowapp.ui.theme.MultiWindowAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Поднимаем состояние темы на верхний уровень
            var darkMode by remember { mutableStateOf(false) }

            MultiWindowAppTheme(darkTheme = darkMode) {
                MainScreen(
                    darkMode = darkMode,
                    onDarkModeChange = { darkMode = it },
                    onNext = { text, dark ->
                        val intent = Intent(this, SecondActivity::class.java)
                        intent.putExtra("info", text)
                        intent.putExtra("darkMode", dark)
                        startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
fun MainScreen(
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    onNext: (String, Boolean) -> Unit
) {
    var androidChecked by remember { mutableStateOf(false) }
    var kotlinChecked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .padding(20.dp)
            .fillMaxSize()
    ) {
        Text(
            text = "Таңдау жасаңыз",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = androidChecked,
                onCheckedChange = { androidChecked = it }
            )
            Spacer(Modifier.width(8.dp))
            Image(
                painter = painterResource(R.drawable.android),
                contentDescription = "Android",
                modifier = Modifier.size(40.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text("Android")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = kotlinChecked,
                onCheckedChange = { kotlinChecked = it }
            )
            Spacer(Modifier.width(8.dp))
            Image(
                painter = painterResource(R.drawable.kotlin),
                contentDescription = "Kotlin",
                modifier = Modifier.size(40.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text("Kotlin")
        }

        Spacer(Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(
                checked = darkMode,
                onCheckedChange = { onDarkModeChange(it) } // обновляем состояние в MainActivity
            )
            Spacer(Modifier.width(8.dp))
            Text(if (darkMode) "Қараңғы режим" else "Жарық режим")
        }

        Spacer(Modifier.height(24.dp))

        Button(onClick = {
            val result = buildString {
                if (androidChecked) append("Android таңдалды\n")
                if (kotlinChecked) append("Kotlin таңдалды\n")
                append(if (darkMode) "Қараңғы режим" else "Жарық режим")
            }
            onNext(result, darkMode)
        }) {
            Text("Келесі терезе")
        }
    }
}
