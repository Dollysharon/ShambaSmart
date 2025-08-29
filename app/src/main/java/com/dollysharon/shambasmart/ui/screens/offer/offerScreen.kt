package com.dollysharon.shambasmart.ui.screens.offer



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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
private val TileYellow = Color(0xFFFFF0B8)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MakeOfferScreen(nav: NavController, listingId: Int) {
    var qty by remember { mutableStateOf("10") }       // 10 units
    var unit by remember { mutableStateOf("90kg bag") }
    var price by remember { mutableStateOf("3200") }   // per unit
    var note by remember { mutableStateOf("Pickup tomorrow morning?") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Make Offer • #$listingId", color = Color(0xFFFFF089)) },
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
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    // tile mock of listing summary
                    Surface(
                        color = TileYellow, shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Fresh Maize (Machakos) • Seller: John", modifier = Modifier.padding(12.dp)) }

                    OutlinedTextField(qty, { qty = it.filter(Char::isDigit) }, label = { Text("Quantity") })
                    OutlinedTextField(unit, { unit = it }, label = { Text("Unit") })
                    OutlinedTextField(price, { price = it.filter(Char::isDigit) }, label = { Text("Price (KES) per unit") })
                    OutlinedTextField(note, { note = it }, label = { Text("Note to seller (optional)") })
                }
            }

            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    // TODO: save offer -> navigate to order/requests or back
                    nav.popBackStack()
                },
                colors = ButtonDefaults.buttonColors(containerColor = DeepGreen, contentColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Check, null); Spacer(Modifier.width(6.dp)); Text("Send Offer")
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun MakeOfferScreenPreview() {
    MakeOfferScreen(rememberNavController(), listingId = 42)
}
