package com.jarvis.jeejai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { JarvisApp() }
    }
}

@Composable
fun JarvisApp() {
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("नमस्ते! मैं JARVIS JEE AI हूँ। Physics, Chemistry या Maths का सवाल लिखो।") }
    var subject by remember { mutableStateOf("Physics") }
    val subjects = listOf("Physics", "Chemistry", "Maths")

    MaterialTheme(colorScheme = darkColorScheme()) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("JARVIS JEE AI", fontSize = 28.sp, color = MaterialTheme.colorScheme.primary)
                Text("Your personal JEE learning assistant", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    subjects.forEach { item ->
                        FilterChip(
                            selected = subject == item,
                            onClick = { subject = item },
                            label = { Text(item) }
                        )
                    }
                }
                Card(shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("AI Teacher", style = MaterialTheme.typography.titleLarge)
                        Text(answer)
                        Text("Mode: Starter demo • Online/Offline AI connection will be added next")
                    }
                }
                OutlinedTextField(
                    value = question,
                    onValueChange = { question = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("$subject question") },
                    placeholder = { Text("अपना JEE सवाल यहाँ लिखो…") },
                    minLines = 2
                )
                Button(
                    onClick = {
                        answer = if (question.isBlank()) {
                            "पहले अपना सवाल लिखो।"
                        } else {
                            "तुम्हारा $subject सवाल मिल गया: “$question”\n\nयह पहला starter build है। अगली build में Online AI और Offline JEE knowledge engine जोड़ा जाएगा।"
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Ask JARVIS") }
                Spacer(Modifier.weight(1f))
                Text("Build 0.1.0 • JEE Main learning app", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
