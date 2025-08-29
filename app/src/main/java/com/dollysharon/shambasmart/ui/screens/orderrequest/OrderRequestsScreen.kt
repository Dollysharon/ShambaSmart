package com.dollysharon.shambasmart.ui.screens.orderrequest


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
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

data class OfferItem(
    val id: String,
    val listingTitle: String,
    val buyer: String,
    val qty: String,
    val price: String,
    var status: String = "Requested"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderRequestsScreen(navController: NavController) {
    val offers = remember {
        mutableStateListOf(
            OfferItem("A-1", "Maize • Machakos", "Mary", "15 bags", "KSh 3,100"),
            OfferItem("A-2", "Tomatoes • Nairobi", "Peter", "20 crates", "KSh 1,900")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Order Requests", color = HeaderYellow) },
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
            items(offers, key = { it.id }) { o ->
                ElevatedCard {
                    ListItem(
                        headlineContent = { Text(o.listingTitle) },
                        supportingContent = { Text("Buyer: ${o.buyer} • ${o.qty} • ${o.price} • Status: ${o.status}") },
                        trailingContent = {
                            Row {
                                IconButton(onClick = { o.status = "Declined" }) {
                                    Icon(Icons.Default.Close, contentDescription = "Decline", tint = Color(0xFFD32F2F))
                                }
                                IconButton(onClick = { o.status = "Accepted" }) {
                                    Icon(Icons.Default.Check, contentDescription = "Accept", tint = DeepGreen)
                                }
                            }
                        },
                        modifier = Modifier.clickable {
                            // Deep link to details if you like:
                            navController.navigate("order/${o.id}")
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun OrderRequestsScreenPreview() {
    OrderRequestsScreen(rememberNavController())
}
