package com.dollysharon.shambasmart.ui.screens.weather

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Thunderstorm
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// --- Brand palette (kept consistent with your app) ---
private val DeepGreen = Color(0xFF0F3D2E)
private val BrandGreen = Color(0xFF165F3A)
private val Cream = Color(0xFFFEF6E6)
private val CardCream = Color(0xFFFDF8EC)

// --- Mock model ---
data class WeatherDay(
    val day: String,          // e.g., "Mon"
    val condition: String,    // "Sunny", "Cloudy", "Showers", "Storm"
    val highC: Int,
    val lowC: Int,
    val rainChance: Int       // percent
)

// Simple mock data (later, replace with real API/Room)
private fun fakeForecast(county: String = "Kiambu"): List<WeatherDay> = listOf(
    WeatherDay("Today",  "Sunny",   highC = 27, lowC = 15, rainChance = 5),
    WeatherDay("Tue",    "Cloudy",  highC = 25, lowC = 16, rainChance = 15),
    WeatherDay("Wed",    "Showers", highC = 23, lowC = 15, rainChance = 60),
    WeatherDay("Thu",    "Sunny",   highC = 28, lowC = 16, rainChance = 10),
    WeatherDay("Fri",    "Storm",   highC = 22, lowC = 14, rainChance = 70),
)

// Pick a Material icon for each condition
@Composable
private fun weatherIconFor(condition: String) = when (condition.lowercase()) {
    "sunny"   -> Icons.Filled.WbSunny
    "cloudy"  -> Icons.Filled.Cloud
    "showers" -> Icons.Filled.WaterDrop
    "storm"   -> Icons.Filled.Thunderstorm
    else      -> Icons.Filled.Cloud
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    navController: NavController,
    county: String = "Kiambu" // later: read from Profile/Setup
) {
    val forecast = remember(county) { fakeForecast(county) }

    Scaffold(
        containerColor = Cream,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BrandGreen),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                title = {
                    Column {
                        Text("Weather", color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text(county, color = Color(0xFFE8F5E9), fontSize = 12.sp)
                    }
                },
                actions = {
                    AssistChip(
                        onClick = { /* change county later */ },
                        label = { Text("Change", color = BrandGreen) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = Color(0xFFB7D9A8) // pill green used elsewhere
                        )
                    )
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Cream)
                .padding(16.dp)
        ) {
            // Today summary card (first item)
            val today = forecast.first()
            ElevatedCard(
                colors = CardDefaults.elevatedCardColors(containerColor = CardCream),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("${today.day} in $county", fontWeight = FontWeight.Bold, color = DeepGreen, fontSize = 18.sp)
                        Spacer(Modifier.height(4.dp))
                        Text(today.condition, color = BrandGreen)
                        Spacer(Modifier.height(6.dp))
                        Text("High ${today.highC}°C • Low ${today.lowC}°C", color = DeepGreen)
                        Text("Rain chance ${today.rainChance}%", color = DeepGreen)
                    }
                    Icon(
                        imageVector = weatherIconFor(today.condition),
                        contentDescription = today.condition,
                        tint = BrandGreen,
                        modifier = Modifier.size(44.dp)
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                "Next Days",
                color = DeepGreen,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                modifier = Modifier.padding(horizontal = 4.dp)
            )

            Spacer(Modifier.height(8.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(forecast.drop(1)) { d ->
                    ElevatedCard(
                        colors = CardDefaults.elevatedCardColors(containerColor = CardCream),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = weatherIconFor(d.condition),
                                    contentDescription = d.condition,
                                    tint = BrandGreen,
                                    modifier = Modifier.size(28.dp)
                                )
                                Spacer(Modifier.width(12.dp))
                                Column {
                                    Text(d.day, color = DeepGreen, fontWeight = FontWeight.SemiBold)
                                    Text(d.condition, color = BrandGreen)
                                }
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("H ${d.highC}°  L ${d.lowC}°", color = DeepGreen, fontWeight = FontWeight.Medium)
                                Text("${d.rainChance}% rain", color = DeepGreen)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WeatherScreenPreview() {
    WeatherScreen(rememberNavController(), county = "Kiambu")
}
