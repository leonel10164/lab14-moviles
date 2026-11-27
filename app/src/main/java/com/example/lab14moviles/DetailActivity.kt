package com.example.lab14moviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

abstract class SectionActivity : ComponentActivity() {
    abstract val section: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Column(Modifier.fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
                    Text(section, style = MaterialTheme.typography.headlineMedium)
                    Text("Vista abierta desde el widget")
                }
            }
        }
    }

}

class ScheduleActivity : SectionActivity() { override val section = "Mi horario" }
class TasksActivity : SectionActivity() { override val section = "Mis tareas" }
