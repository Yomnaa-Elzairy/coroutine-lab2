package com.example.lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab2.ui.theme.Lab2Theme
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SearchScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun SearchScreen(
    modifier: Modifier =Modifier
) {

    val names = listOf("Ahmed", "Ali", "Mona", "Mahmoud", "Yara", "youssef", "Salma", "sara")

    val scope = rememberCoroutineScope()

    val searchFlow = remember { MutableSharedFlow<String>(replay = 1) }

    var filteredNames by remember { mutableStateOf(names) }
    var text by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        searchFlow.collect { query ->
            filteredNames =
                if (query.isBlank()) {
                    names
                } else {
                    names.filter { name ->
                        name.startsWith(query, ignoreCase = true)
                    }
                }
        }
    }
    Column(modifier = modifier.padding(16.dp)) {

        OutlinedTextField(
            value = text,
            onValueChange = {
                text = it
                scope.launch {
                    searchFlow.emit(it)
                }
            },
            label = { Text("Search") },
            modifier = modifier.fillMaxWidth()
        )

        Spacer(modifier = modifier.height(16.dp))

        LazyColumn {
            items(filteredNames) { name ->
                Text(text = name, fontSize = 20.sp)
            }
        }
    }
}