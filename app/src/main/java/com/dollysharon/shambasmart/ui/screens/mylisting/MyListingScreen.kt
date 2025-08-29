package com.dollysharon.shambasmart.ui.screens.mylisting

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.dollysharon.shambasmart.navigation.ROUT_ADD_LISTING
import com.dollysharon.shambasmart.navigation.listingDetailsRoute

// -------- Home palette tokens --------
private val DarkGreen = Color(0xFF0F3D2E)
private val DeepGreen = Color(0xFF166534)
private val Cream = Color(0xFFFEF6E6)
private val HeaderYellow = Color(0xFFFFF089)
private val SuccessGreen = Color(0xFF2E7D32)

data class MyListing(val id: Int, val crop: String, val price: String, val county: String, val qty: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyListingsScreen(navController: NavController) {
    val listings = remember {
        mutableStateListOf(
            MyListing(1, "Maize", "KSh 3,200 / 90kg bag", "Machakos", "120 bags"),
            MyListing(2, "Beans (Rosecoco)", "KSh 7,800 / 50kg", "Kitale", "50 bags"),
            MyListing(3, "Tomatoes", "KSh 2,000 / crate", "Nairobi", "30 crates")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Listings", color = HeaderYellow) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkGreen)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(ROUT_ADD_LISTING) },
                containerColor = DeepGreen,
                contentColor = Color.White
            ) { Icon(Icons.Default.Add, contentDescription = "Add Listing") }
        }
    ) { inner ->
        val base = Modifier
            .padding(inner)
            .fillMaxSize()
            .background(Cream)
            .padding(12.dp)

        if (listings.isEmpty()) {
            Box(base, contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No listings yet. Tap + to add.", color = Color.DarkGray)
            }
        } else {
            LazyColumn(base, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(listings) { item ->
                    ElevatedCard {
                        ListItem(
                            headlineContent = { Text(item.crop, color = SuccessGreen) },
                            supportingContent = { Text("${item.county} • ${item.qty}") },
                            trailingContent = {
                                Text(item.price, style = MaterialTheme.typography.titleMedium, color = SuccessGreen)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { navController.navigate(listingDetailsRoute(item.id)) }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun MyListingsScreenPreview() {
    MyListingsScreen(rememberNavController())
}
