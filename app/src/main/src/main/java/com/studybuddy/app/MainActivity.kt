
package com.studybuddy.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudyBuddyApp()
        }
    }
}

@Composable
fun StudyBuddyApp() {
    var selected by remember { mutableStateOf("Home") }

    val blue = Color(0xFF2563EB)

    MaterialTheme {
        Scaffold(
            containerColor = Color(0xFFF5F8FF),
            bottomBar = {
                NavigationBar {
                    listOf("Home", "Notes", "Quiz", "Profile").forEach {
                        NavigationBarItem(
                            selected = selected == it,
                            onClick = { selected = it },
                            icon = { Text("●") },
                            label = { Text(it) }
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(20.dp)
            ) {
                item {
                    Text(
                        "StudyBuddy 📚",
                        fontSize = 28.sp,
                        color = blue
                    )
                    Text("Learn smarter, every day!")
                    Spacer(Modifier.height(24.dp))
                }

                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = blue
                        ),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(Modifier.padding(22.dp)) {
                            Text(
                                "Welcome, Student!",
                                color = Color.White,
                                fontSize = 23.sp
                            )
                            Text(
                                "Your learning journey starts here.",
                                color = Color.White
                            )
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                    Text("Explore Subjects", fontSize = 21.sp)
                    Spacer(Modifier.height(12.dp))
                }

                items(
                    listOf(
                        "Biology",
                        "Anatomy",
                        "Pharmaceutics",
                        "Pharmaceutical Chemistry"
                    )
                ) { subject ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("📖  $subject", fontSize = 17.sp)
                        }
                    }
                }

                item {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        "Selected: $selected",
                        color = blue
                    )
                }
            }
        }
    }
}
