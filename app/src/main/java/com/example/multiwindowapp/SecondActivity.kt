package com.example.multiwindowapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.multiwindowapp.ui.theme.MultiWindowAppTheme

class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val info = intent.getStringExtra("info") ?: "Нет данных"
        val darkMode = intent.getBooleanExtra("darkMode", false)

        setContent {
            MultiWindowAppTheme(darkTheme = darkMode) {
                SecondScreen(info) {
                    finish()
                }
            }
        }
    }
}

@Composable
fun SecondScreen(info: String, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Сіз таңдадыңыз:",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = info,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { onBack() }) {
            Text("Артқа")
        }
    }
}
