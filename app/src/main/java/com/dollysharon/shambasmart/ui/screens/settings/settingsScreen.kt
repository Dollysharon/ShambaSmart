package com.dollysharon.shambasmart.ui.screens.settings


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

/* palette */
private val DarkGreen = Color(0xFF0F3D2E)
private val Cream = Color(0xFFFFF7E3)
private val HeaderYellow = Color(0xFFFFF089)
private val DeepGreen = Color(0xFF166534)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavController) {
    var pushEnabled by remember { mutableStateOf(true) }
    var priceAlerts by remember { mutableStateOf(true) }

    val counties = listOf("Nairobi","Kiambu","Machakos","Kajiado","Nakuru","Nyeri","Mombasa","Kisumu")
    var county by remember { mutableStateOf(counties.first()) }
    var countyExpanded by remember { mutableStateOf(false) }

    val langs = listOf("English","Kiswahili")
    var lang by remember { mutableStateOf(langs.first()) }
    var langExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings", color = HeaderYellow) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = HeaderYellow)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkGreen)
            )
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize()
                .background(Cream)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ElevatedCard {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ListItem(
                        leadingContent = { Icon(Icons.Default.Notifications, contentDescription = null, tint = DeepGreen) },
                        headlineContent = { Text("Push notifications") },
                        trailingContent = {
                            Switch(checked = pushEnabled, onCheckedChange = { pushEnabled = it })
                        }
                    )
                    ListItem(
                        headlineContent = { Text("Price alerts") },
                        supportingContent = { Text("Get changes for your saved crops") },
                        trailingContent = {
                            Switch(checked = priceAlerts, onCheckedChange = { priceAlerts = it })
                        }
                    )
                }
            }

            ElevatedCard {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ListItem(
                        leadingContent = { Icon(Icons.Default.Language, contentDescription = null, tint = DeepGreen) },
                        headlineContent = {
                            ExposedDropdownMenuBox(expanded = langExpanded, onExpandedChange = { langExpanded = it }) {
                                OutlinedTextField(
                                    value = lang, onValueChange = {}, readOnly = true, label = { Text("Language") },
                                    modifier = Modifier.menuAnchor().fillMaxWidth()
                                )
                                ExposedDropdownMenu(expanded = langExpanded, onDismissRequest = { langExpanded = false }) {
                                    langs.forEach {
                                        DropdownMenuItem(text = { Text(it) }, onClick = { lang = it; langExpanded = false })
                                    }
                                }
                            }
                        }
                    )
                    ListItem(
                        leadingContent = { Icon(Icons.Default.LocationOn, contentDescription = null, tint = DeepGreen) },
                        headlineContent = {
                            ExposedDropdownMenuBox(expanded = countyExpanded, onExpandedChange = { countyExpanded = it }) {
                                OutlinedTextField(
                                    value = county, onValueChange = {}, readOnly = true, label = { Text("Default county") },
                                    modifier = Modifier.menuAnchor().fillMaxWidth()
                                )
                                ExposedDropdownMenu(expanded = countyExpanded, onDismissRequest = { countyExpanded = false }) {
                                    counties.forEach {
                                        DropdownMenuItem(text = { Text(it) }, onClick = { county = it; countyExpanded = false })
                                    }
                                }
                            }
                        }
                    )
                }
            }

            Button(
                onClick = { /* TODO: persist to DataStore if you want */ },
                colors = ButtonDefaults.buttonColors(containerColor = DeepGreen, contentColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) { Text("Save changes") }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun SettingsPreview() {
    SettingsScreen(rememberNavController())
}
