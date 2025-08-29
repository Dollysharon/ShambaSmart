package com.dollysharon.shambasmart.ui.screens.tip

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Nature
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// Brand colors (matching your Home/Splash styles)
private val DeepGreen = Color(0xFF0F3D2E)
private val BrandGreen = Color(0xFF165F3A)
private val Cream = Color(0xFFFEF6E6)
private val TileYellow = Color(0xFFFFF0B8)
private val PillGreen = Color(0xFFB7D9A8)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TipScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Planting", "Care", "Pests", "Harvest")
    var query by remember { mutableStateOf("") }
    val scroll = rememberScrollState()

    Scaffold(
        containerColor = Cream,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BrandGreen),
                title = {
                    Text(
                        "Crop Tips",
                        color = Color(0xFFF2FAF2),
                        fontWeight = FontWeight.ExtraBold
                    )
                },
                actions = {
                    IconButton(onClick = { /* filters */ }) {
                        Icon(Icons.Default.FilterList, contentDescription = "Filter", tint = Color(0xFFF2FAF2))
                    }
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
            // Search
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search tips, e.g. 'maize spacing'") },
                leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) }
            )

            Spacer(Modifier.height(12.dp))

            // Tabs
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.Transparent,
                edgePadding = 0.dp,
                divider = {}
            ) {
                tabs.forEachIndexed { index, label ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                label,
                                fontWeight = if (selectedTab == index) FontWeight.SemiBold else FontWeight.Normal,
                                color = if (selectedTab == index) BrandGreen else DeepGreen.copy(alpha = 0.7f)
                            )
                        }
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Filter chips (simple mock)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(onClick = { /* soil */ }, label = { Text("Soil") })
                AssistChip(onClick = { /* watering */ }, label = { Text("Watering") })
                AssistChip(onClick = { /* fertilizer */ }, label = { Text("Fertilizer") })
            }

            Spacer(Modifier.height(16.dp))

            // Tips list (mock content → swap with Room/Network later)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scroll),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TipCard(
                    title = "Maize: Ideal Spacing",
                    body = "Plant seeds 25–30cm apart in rows 75cm apart for good airflow and sunlight.",
                    icon = Icons.Default.Nature
                )
                TipCard(
                    title = "Tomatoes: Mulching",
                    body = "Use dry grass or straw to keep moisture, reduce weeds, and prevent soil splash.",
                    icon = Icons.Default.TipsAndUpdates
                )
                TipCard(
                    title = "Beans: Watering Rhythm",
                    body = "Water early morning or late evening, especially during flowering and pod set.",
                    icon = Icons.Default.MenuBook
                )
                TipCard(
                    title = "Pests: Fall Armyworm",
                    body = "Inspect leaves weekly. Handpick early, use recommended biocontrols or traps.",
                    icon = Icons.Default.BugReport
                )
            }
        }
    }
}

@Composable
private fun TipCard(
    title: String,
    body: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    ElevatedCard(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = TileYellow),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = PillGreen,
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = BrandGreen,
                    modifier = Modifier.padding(10.dp)
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = DeepGreen, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(4.dp))
                Text(body, style = MaterialTheme.typography.bodyMedium, color = DeepGreen.copy(alpha = 0.9f))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TipScreenPreview() {
    TipScreen(rememberNavController())
}
