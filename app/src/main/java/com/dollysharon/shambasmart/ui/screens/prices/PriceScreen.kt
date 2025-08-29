package com.dollysharon.shambasmart.ui.screens.prices

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

data class CropPrice(
    val crop: String,
    val market: String,
    val unit: String = "kg",
    val priceKes: Int,
    val trendUp: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PriceScreen(navController: NavController) {
    val items = listOf(
        CropPrice("Beans", "Kitui", priceKes = 90, trendUp = true),
        CropPrice("Maize", "Nairobi", priceKes = 3200, unit = "90kg bag", trendUp = false),
        CropPrice("Sukuma Wiki", "Kisumu", priceKes = 20, unit = "bunch", trendUp = true),
        CropPrice("Tomatoes", "Nakuru", priceKes = 120, unit = "kg", trendUp = false),
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Market Prices", fontWeight = FontWeight.SemiBold) })
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items) { row ->
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(row.crop, style = MaterialTheme.typography.titleMedium)
                            Text("${row.market} • per ${row.unit}", style = MaterialTheme.typography.bodySmall)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("KSh ${row.priceKes}", style = MaterialTheme.typography.titleMedium)
                            Icon(
                                imageVector = if (row.trendUp) Icons.Filled.ArrowDropDown else Icons.Filled.ArrowDropDown,
                                contentDescription = null,
                                tint = if (row.trendUp) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}

/** Previews (appearance unchanged) */
@Preview(showBackground = true)
@Composable
fun PriceScreenPreview() {
    PriceScreen(rememberNavController())
}
