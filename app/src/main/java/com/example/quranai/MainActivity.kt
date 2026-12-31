package com.example.quranai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DailyGuideScreen()
                }
            }
        }
    }
}

private data class ReflectionPrompt(
    val verseReference: String,
    val verseFocus: String,
    val reflectionQuestion: String,
)

private val prompts = listOf(
    ReflectionPrompt(
        "Quran 13:28",
        "Peace comes through remembrance.",
        "What helps you return to calm remembrance today?",
    ),
    ReflectionPrompt(
        "Quran 2:286",
        "A person is not asked beyond their capacity.",
        "What is one manageable step you can take with hope today?",
    ),
    ReflectionPrompt(
        "Quran 94:5-6",
        "Ease comes with hardship.",
        "Which hardship may also be opening a new path for you?",
    ),
)

@Composable
private fun DailyGuideScreen() {
    var promptIndex by remember { mutableIntStateOf(0) }
    val prompt = prompts[promptIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Daily Quran Reflection", style = MaterialTheme.typography.headlineMedium)
        Text(
            "A short prompt for reading, understanding, and reflecting.",
            style = MaterialTheme.typography.bodyMedium,
        )
        Card {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(prompt.verseReference, style = MaterialTheme.typography.labelLarge)
                Text(prompt.verseFocus, style = MaterialTheme.typography.titleLarge)
                Text(prompt.reflectionQuestion)
            }
        }
        Button(onClick = {
            promptIndex = (promptIndex + 1) % prompts.size
        }) {
            Text("Next reflection")
        }
        Text(
            "This guide provides reflection prompts, not a fatwa. " +
                "For rulings or personal religious decisions, consult a qualified scholar.",
            style = MaterialTheme.typography.bodySmall,
        )
    }
}
