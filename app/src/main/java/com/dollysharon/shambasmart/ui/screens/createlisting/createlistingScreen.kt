package com.dollysharon.shambasmart.ui.screens.createlisting

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController



// -------- Home palette tokens --------
private val DarkGreen = Color(0xFF0F3D2E)
private val DeepGreen = Color(0xFF166534)
private val Cream = Color(0xFFFEF6E6)
private val HeaderYellow = Color(0xFFFFF089)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatelistingScreen(navController: NavController) {
    val context = LocalContext.current
    var crop by remember { mutableStateOf("") }
    var qtyKg by remember { mutableStateOf("") }
    var priceKes by remember { mutableStateOf("") }
    var county by remember { mutableStateOf("Nairobi") }
    var unit by remember { mutableStateOf("kg") }

    val counties = listOf("Nairobi","Kiambu","Machakos","Kajiado","Nakuru","Nyeri","Murang’a","Mombasa","Kisumu","Uasin Gishu","Kericho","Embu","Meru","Kitui")
    val units = listOf("kg", "90kg bag", "bunch", "piece")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sell Produce", color = HeaderYellow) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkGreen)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Cream)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            ElevatedCard {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(value = crop, onValueChange = { crop = it }, label = { Text("Crop name (e.g., Maize)") }, modifier = Modifier.fillMaxWidth())

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = qtyKg,
                            onValueChange = { if (it.all(Char::isDigit)) qtyKg = it },
                            label = { Text("Quantity") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f)
                        )

                        var unitExpanded by remember { mutableStateOf(false) }
                        ExposedDropdownMenuBox(expanded = unitExpanded, onExpandedChange = { unitExpanded = !unitExpanded }) {
                            OutlinedTextField(value = unit, onValueChange = {}, readOnly = true, label = { Text("Unit") }, modifier = Modifier.menuAnchor().weight(1f))
                            ExposedDropdownMenu(expanded = unitExpanded, onDismissRequest = { unitExpanded = false }) {
                                units.forEach { DropdownMenuItem(text = { Text(it) }, onClick = { unit = it; unitExpanded = false }) }
                            }
                        }
                    }

                    OutlinedTextField(
                        value = priceKes,
                        onValueChange = { if (it.all(Char::isDigit)) priceKes = it },
                        label = { Text("Price (KES) per $unit") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )

                    var countyExpanded by remember { mutableStateOf(false) }
                    ExposedDropdownMenuBox(expanded = countyExpanded, onExpandedChange = { countyExpanded = !countyExpanded }) {
                        OutlinedTextField(value = county, onValueChange = {}, readOnly = true, label = { Text("County") }, modifier = Modifier.menuAnchor().fillMaxWidth())
                        ExposedDropdownMenu(expanded = countyExpanded, onDismissRequest = { countyExpanded = false }) {
                            counties.forEach { DropdownMenuItem(text = { Text(it) }, onClick = { county = it; countyExpanded = false }) }
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = { navController.popBackStack() }, colors = ButtonDefaults.outlinedButtonColors(contentColor = DeepGreen), modifier = Modifier.weight(1f)) {
                    Text("Cancel")
                }
                Button(
                    onClick = {
                        val ok = crop.isNotBlank() && qtyKg.isNotBlank() && priceKes.isNotBlank()
                        if (!ok) { Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show(); return@Button }
                        Toast.makeText(context, "Listing created!", Toast.LENGTH_SHORT).show()
                        navController.navigate("marketplace") { launchSingleTop = true }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DeepGreen, contentColor = Color.White),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.Check, contentDescription = null); Spacer(Modifier.width(6.dp)); Text("Post Listing")
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun CreatelistingScreenPreview() {
    CreatelistingScreen(rememberNavController())
}
