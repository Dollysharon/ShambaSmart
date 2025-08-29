package com.dollysharon.shambasmart.ui.screens.notification

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// Palette
private val DarkGreen = Color(0xFF0F3D2E)
private val DeepGreen = Color(0xFF166534)
private val Cream = Color(0xFFFEF6E6)
private val HeaderYellow = Color(0xFFFFF089)
private val TileYellow = Color(0xFFFFF0B8)
private val SuccessGreen = Color(0xFF2E7D32)
private val DangerRed = Color(0xFFD32F2F)

enum class NotificationType { MESSAGE, OFFER, ORDER }

data class NotificationItem(
    val id: String,
    val title: String,
    val body: String,
    val time: String,
    val type: NotificationType,
    val unread: Boolean = true
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(navController: NavController) {
    val items = remember {
        mutableStateListOf(
            NotificationItem("1", "New message from John", "Can deliver tomorrow morning.", "2m", NotificationType.MESSAGE, true),
            NotificationItem("2", "Offer update", "Your offer 3,100 KSh/90kg was accepted.", "15m", NotificationType.OFFER, true),
            NotificationItem("3", "Order status", "Order #A-204 confirmed for pickup.", "1h", NotificationType.ORDER, false)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notifications", color = HeaderYellow) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkGreen),
                actions = {
                    TextButton(
                        onClick = {
                            // ✅ API-21 safe: reassign each element so Compose sees the change
                            for (i in items.indices) {
                                val n = items[i]
                                if (n.unread) items[i] = n.copy(unread = false)
                            }
                        }
                    ) {
                        Text("Mark all read", color = HeaderYellow)
                    }
                }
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
            items(items, key = { it.id }) { n ->
                val (icon, tint, chipBg) = when (n.type) {
                    NotificationType.MESSAGE -> Triple(Icons.Default.Chat, DeepGreen, TileYellow)
                    NotificationType.OFFER -> Triple(Icons.Default.Info, SuccessGreen, TileYellow)
                    NotificationType.ORDER -> Triple(Icons.Default.ShoppingCart, DeepGreen, TileYellow)
                }
                ElevatedCard {
                    ListItem(
                        leadingContent = { Icon(icon, contentDescription = null, tint = tint) },
                        headlineContent = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(n.title)
                                if (n.unread) {
                                    Spacer(Modifier.width(8.dp))
                                    AssistChip(
                                        onClick = {},
                                        label = { Text("NEW") },
                                        colors = AssistChipDefaults.assistChipColors(
                                            containerColor = chipBg,
                                            labelColor = DeepGreen
                                        )
                                    )
                                }
                            }
                        },
                        supportingContent = { Text(n.body) },
                        trailingContent = {
                            Column(horizontalAlignment = Alignment.End) {
                                Text(n.time, color = Color.Gray)
                                if (!n.unread) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            Icons.Default.CheckCircle,
                                            contentDescription = null,
                                            tint = SuccessGreen,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(Modifier.width(4.dp))
                                        Text("Read", color = Color.Gray)
                                    }
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun NotificationsScreenPreview() {
    NotificationsScreen(rememberNavController())
}
