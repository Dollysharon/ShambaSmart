package com.dollysharon.shambasmart.ui.screens.setup



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.dollysharon.shambasmart.navigation.ROUT_HOME

@Composable
fun SetupScreen(navController: NavController) {
    var selectedRole by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F4F4))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Karibu ShambaSmart!",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF388E3C),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Before we begin, tell us how you’ll be using the app.",
            fontSize = 16.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Buyer Button
        Button(
            onClick = { selectedRole = "Buyer" },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (selectedRole == "Buyer") Color(0xFF388E3C) else Color.LightGray
            )
        ) {
            Text(
                text = "I want to buy produce",
                color = if (selectedRole == "Buyer") Color.White else Color.Black,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Seller Button
        Button(
            onClick = { selectedRole = "Seller" },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (selectedRole == "Seller") Color(0xFF388E3C) else Color.LightGray
            )
        ) {
            Text(
                text = "I want to sell produce",
                color = if (selectedRole == "Seller") Color.White else Color.Black,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Continue Button
        Button(
            onClick = {
                if (selectedRole.isNotEmpty()) {
                    // Save role to DB or SharedPreferences
                    navController.navigate(route = ROUT_HOME) { launchSingleTop = true }
                }
            },
            enabled = selectedRole.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
        ) {
            Text("Continue", color = Color.White, fontSize = 16.sp)
        }
    }
}
