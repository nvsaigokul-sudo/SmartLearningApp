package com.example.smartlearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                App()
            }
        }
    }
}

//////////////////////////////////////////////////

@Composable
fun App() {
    var screen by remember { mutableStateOf("splash") }

    when (screen) {
        "splash" -> SplashScreen { screen = "dashboard" }
        "dashboard" -> DashboardScreen { screen = "profile" }
        "profile" -> ProfileScreen { screen = "dashboard" }
    }
}

//////////////////////////////////////////////////

@Composable
fun SplashScreen(onNext: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2000)
        onNext()
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Smart Learning App")
            Spacer(modifier = Modifier.height(20.dp))
            CircularProgressIndicator()
        }
    }
}

//////////////////////////////////////////////////

data class Course(val title: String, val progress: Float)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(goProfile: () -> Unit) {

    val courses = listOf(
        Course("Java", 0.7f),
        Course("Android", 0.5f),
        Course("AI", 0.3f)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dashboard") },
                actions = {
                    IconButton(onClick = { goProfile() }) {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    }
                }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            item {
                Text("Courses", Modifier.padding(10.dp))
            }

            items(courses) { course ->
                Column(Modifier.padding(10.dp)) {
                    Text(course.title)

                    // ✅ FIXED (latest API)
                    LinearProgressIndicator(
                        progress = { course.progress },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(10.dp))
                TechGrid()
            }
        }
    }
}

//////////////////////////////////////////////////

data class Tech(val name: String, var rating: Float = 0f)

@Composable
fun TechGrid() {

    var selected by remember { mutableStateOf("All") }

    val techList = remember {
        mutableStateListOf(
            Tech("Java"),
            Tech("Android"),
            Tech("AI"),
            Tech("Kotlin"),
            Tech("Cybersecurity")
        )
    }

    Column(modifier = Modifier.fillMaxWidth()) {

        var expanded by remember { mutableStateOf(false) }

        Box(modifier = Modifier.padding(10.dp)) {
            Button(onClick = { expanded = true }) {
                Text(selected)
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                listOf("All", "Programming", "Security").forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            selected = it
                            expanded = false
                        }
                    )
                }
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.height(300.dp) // ✅ IMPORTANT FIX
        ) {
            items(techList) { tech ->

                var rating by remember { mutableStateOf(tech.rating) }

                Column(
                    modifier = Modifier
                        .padding(10.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(tech.name)

                    Slider(
                        value = rating,
                        onValueChange = {
                            rating = it
                            tech.rating = it
                        },
                        valueRange = 0f..5f
                    )

                    Text("Rating: ${rating}")
                }
            }
        }
    }
}

//////////////////////////////////////////////////

@Composable
fun ProfileScreen(goBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Student Profile")
        Text("Name: Sai")
        Text("Course: CSE")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { goBack() }) {
            Text("Back")
        }
    }
}