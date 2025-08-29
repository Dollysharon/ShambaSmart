package com.dollysharon.shambasmart.ui.screens.marketplace

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.dollysharon.shambasmart.R
import com.dollysharon.shambasmart.ui.components.SearchFilterBar

// Simple model used by the list (unchanged)
data class Listing(
    val title: String,
    val price: String,
    val seller: String,
    val imageRes: Int? = null
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MarketplaceScreenShamba(navController: NavController) {
    // Demo data (unchanged)
    val listings = remember {
        listOf(
            Listing("Fresh Maize", "KSh 3,200 / 90kg bag", "Mkulima John", R.drawable.ic_maize),
            Listing("Tomatoes", "KSh 120 / kg", "Mama Mboga Jane", R.drawable.ic_tomato),
            Listing("Beans (Njahi)", "KSh 90 / kg", "Peter K", R.drawable.ic_beans),
            Listing("Avocados", "KSh 15 each", "Rose W.", R.drawable.ic_avocado)
        )
    }

    // Search state (query only for now; county/unit kept for future wiring)
    var query by remember { mutableStateOf("") }

    // Filtered view of the list (title or seller contains query)
    val filtered = remember(listings, query) {
        if (query.isBlank()) listings
        else listings.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.seller.contains(query, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Marketplace", fontWeight = FontWeight.SemiBold) },
                actions = {
                    IconButton(onClick = { /* TODO: open cart */ }) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = "Cart")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // 🔎 Search / Filters (county & unit returned but not used yet)
            SearchFilterBar(
                onApply = { q, _, _ ->
                    query = q
                    // NOTE: If you later add county/unit to Listing or your VM, use them here too.
                }
            )

            Spacer(Modifier.height(12.dp))

            // Results
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filtered) { item ->
                    ElevatedCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                // TODO: navigate to detail or listing page
                            }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            item.imageRes?.let { resId ->
                                Image(
                                    painter = painterResource(id = resId),
                                    contentDescription = item.title,
                                    modifier = Modifier
                                        .size(60.dp)
                                        .padding(end = 12.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.title, style = MaterialTheme.typography.titleMedium)
                                Text(item.price, style = MaterialTheme.typography.bodyMedium)
                                Text(
                                    text = "Seller: ${item.seller}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/** Preview */
@Preview(showBackground = true)
@Composable
fun MarketplaceScreenPreview() {
    MarketplaceScreenShamba(rememberNavController())
}
