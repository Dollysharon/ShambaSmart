package com.dollysharon.shambasmart.ui.screens.orders



import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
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

data class OrderItem(
    val id: String,
    val title: String,
    val qty: String,
    val price: String,
    val status: String // Requested / Accepted / Completed / Cancelled
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrdersScreen(navController: NavController) {
    val orders = remember {
        mutableStateListOf(
            OrderItem("O-1001", "Maize • Machakos", "10 bags", "KSh 31,000", "Accepted"),
            OrderItem("O-1002", "Tomatoes • Nairobi", "20 crates", "KSh 38,000", "Requested")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Orders", color = HeaderYellow) },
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
            items(orders, key = { it.id }) { o ->
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { navController.navigate("order/${o.id}") }
                ) {
                    ListItem(
                        headlineContent = { Text(o.title) },
                        supportingContent = { Text("${o.qty} • ${o.price}") },
                        trailingContent = {
                            AssistChip(
                                onClick = { /* no-op */ },
                                label = { Text(o.status) },
                                colors = AssistChipDefaults.assistChipColors(
                                    containerColor = if (o.status == "Accepted") Color(0xFFDFF5E1) else Color(0xFFFFF0B8),
                                    labelColor = DeepGreen
                                )
                            )
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun OrdersScreenPreview() {
    OrdersScreen(rememberNavController())
}
