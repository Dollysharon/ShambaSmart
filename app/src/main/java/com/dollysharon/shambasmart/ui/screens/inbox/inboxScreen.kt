package com.dollysharon.shambasmart.ui.screens.inbox



import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.MarkEmailRead
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.dollysharon.shambasmart.navigation.chatRoute

/* palette */
private val DarkGreen = Color(0xFF0F3D2E)
private val Cream = Color(0xFFFFF7E3)
private val HeaderYellow = Color(0xFFFFF089)
private val DeepGreen = Color(0xFF166534)

data class Conversation(val id: String, val name: String, val last: String, var unread: Int)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InboxScreen(navController: NavController) {
    val items = remember {
        mutableStateListOf(
            Conversation("t1", "John (Maize)", "Can deliver tomorrow.", 2),
            Conversation("t2", "Mary (Tomatoes)", "Ok, see you.", 0),
            Conversation("t3", "Peter (Beans)", "What’s your price?", 1),
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Inbox", color = HeaderYellow) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = HeaderYellow)
                    }
                },
                actions = {
                    IconButton(onClick = {
                        // mark-all-read (API 21 safe)
                        for (i in items.indices) if (items[i].unread > 0) items[i] = items[i].copy(unread = 0)
                    }) { Icon(Icons.Default.MarkEmailRead, contentDescription = "Mark all read", tint = HeaderYellow) }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkGreen)
            )
        }
    ) { inner ->
        LazyColumn(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize()
                .background(Cream)
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(items, key = { it.id }) { c ->
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate(chatRoute(c.id)) }
                ) {
                    ListItem(
                        leadingContent = { Icon(Icons.Default.Chat, contentDescription = null, tint = DeepGreen) },
                        headlineContent = { Text(c.name) },
                        supportingContent = { Text(c.last, maxLines = 1) },
                        trailingContent = { if (c.unread > 0) Badge { Text("${c.unread}") } }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun InboxPreview() {
    InboxScreen(rememberNavController())
}
