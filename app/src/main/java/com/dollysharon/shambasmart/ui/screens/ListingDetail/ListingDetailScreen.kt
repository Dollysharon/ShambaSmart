package com.dollysharon.shambasmart.ui.screens.listing

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// -------- Home palette tokens --------
private val DarkGreen = Color(0xFF0F3D2E)
private val DeepGreen = Color(0xFF166534)
private val Cream = Color(0xFFFEF6E6)
private val TileYellow = Color(0xFFFFF0B8)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListingDetailsScreen(navController: NavController, listingId: Int) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Listing #$listingId", color = Color(0xFFFFF089)) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkGreen)
            )
        },
        bottomBar = {
            BottomAppBar(containerColor = Color.White, actions = {
                Text("KSh — / unit • Qty: —", modifier = Modifier.padding(start = 16.dp))
            }, floatingActionButton = {
                ExtendedFloatingActionButton(
                    onClick = { navController.navigate("chat/${listingId}_seller") },
                    containerColor = DeepGreen,
                    contentColor = Color.White,
                    icon = { Icon(Icons.Default.Chat, contentDescription = null) },
                    text = { Text("Message Seller") }
                )
            })
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize()
                .background(Cream)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            ElevatedCard(modifier = Modifier.fillMaxWidth().height(200.dp)) { /* image placeholder */ }

            Spacer(Modifier.height(16.dp))
            Text("Fresh Maize (Grade 1)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = DeepGreen)
            Spacer(Modifier.height(6.dp))
            Text("KSh 3,200 / 90kg bag", color = DeepGreen)

            Spacer(Modifier.height(10.dp))
            AssistChip(
                onClick = {},
                label = { Text("Machakos") },
                leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null) },
                colors = AssistChipDefaults.assistChipColors(containerColor = TileYellow)
            )

            Spacer(Modifier.height(16.dp))
            Text("Details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = DeepGreen)
            Spacer(Modifier.height(8.dp))
            ElevatedCard { Text("• Moisture ≤ 13%\n• Stock: 120 bags\n• Harvested: 2 weeks ago\n• Delivery: Negotiable", modifier = Modifier.padding(16.dp)) }

            Spacer(Modifier.height(16.dp))
            Text("Seller", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = DeepGreen)
            Spacer(Modifier.height(8.dp))
            ElevatedCard { Text("Mkulima John • ★ 4.7 (23 reviews)", modifier = Modifier.padding(16.dp)) }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun ListingDetailsScreenPreview() {
    ListingDetailsScreen(rememberNavController(), 42)
}
