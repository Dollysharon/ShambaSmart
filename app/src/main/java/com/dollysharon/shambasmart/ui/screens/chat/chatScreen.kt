package com.dollysharon.shambasmart.ui.screens.chat



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

/* palette */
private val DarkGreen = Color(0xFF0F3D2E)
private val Cream = Color(0xFFFFF7E3)
private val HeaderYellow = Color(0xFFFFF089)
private val DeepGreen = Color(0xFF166534)

data class Msg(val id: String, val me: Boolean, val text: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(navController: NavController, threadId: String, peerName: String) {
    var text by remember { mutableStateOf("") }
    val msgs = remember {
        mutableStateListOf(
            Msg("1", false, "Habari!"),
            Msg("2", true,  "Niaje, poa!"),
            Msg("3", false, "Can deliver tomorrow at 10am.")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(peerName, color = HeaderYellow) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = HeaderYellow)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkGreen)
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Cream)
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = text, onValueChange = { text = it },
                    modifier = Modifier.weight(1f), placeholder = { Text("Type a message") }
                )
                Spacer(Modifier.width(8.dp))
                FilledTonalButton(onClick = {
                    if (text.isNotBlank()) {
                        msgs.add(Msg("${System.currentTimeMillis()}", true, text.trim()))
                        text = ""
                    }
                }) {
                    Icon(Icons.Default.Send, contentDescription = "Send")
                }
            }
        }
    ) { inner ->
        LazyColumn(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize()
                .background(Cream)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(msgs, key = { it.id }) { m ->
                val bg = if (m.me) Color(0xFFDFF5E1) else Color.White
                val align = if (m.me) Alignment.CenterEnd else Alignment.CenterStart
                Box(Modifier.fillMaxWidth(), contentAlignment = align) {
                    Surface(color = bg, shape = RoundedCornerShape(14.dp), tonalElevation = 1.dp) {
                        Text(m.text, modifier = Modifier.padding(12.dp), textAlign = TextAlign.Start)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun ChatPreview() {
    ChatScreen(rememberNavController(), threadId = "t1", peerName = "John")
}
