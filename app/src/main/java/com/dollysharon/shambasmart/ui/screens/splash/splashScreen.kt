package com.dollysharon.shambasmart.ui.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons

import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.dollysharon.shambasmart.navigation.ROUT_LOGIN
import com.dollysharon.shambasmart.R

private val DeepGreen = Color(0xFF0F3D2E)
private val BrandGreen = Color(0xFF165F3A)
private val Cream = Color(0xFFFEF6E6)

@Composable
fun SplashScreen(
    navController: NavController,
    onContinue: () -> Unit = { navController.navigate(ROUT_LOGIN) { launchSingleTop = true } }
) {
    // whole screen background
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream),
        contentAlignment = Alignment.TopCenter
    ) {
        // “card” area with big rounded corners like the mock
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Color(0xFFFDF8EC)) // slightly deeper cream to pop off outer bg
                .padding(horizontal = 24.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Hero illustration area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(360.dp),
                contentAlignment = Alignment.Center
            ) {
                // Replace these two with your own SVG/PNGs when ready
                // 1) Phone mock/hero (wide)
                // Use your combined hero illustration directly
                Image(
                    painter = painterResource(id = R.drawable.hero_combined), // <- save your new PNG/SVG in res/drawable
                    contentDescription = "SmartShamba Hero",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )

            }

            Spacer(Modifier.height(8.dp))

            // Title
            Text(
                text = "SmartShamba",
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BrandGreen,
                letterSpacing = (-0.5).sp
            )

            Spacer(Modifier.height(6.dp))

            // Tagline
            Text(
                text = "Better harvests. Better prices.",
                fontSize = 18.sp,
                color = DeepGreen
            )

            Spacer(Modifier.weight(1f))

            // Round arrow button (bottom center)
            IconButton(
                onClick = onContinue,
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(DeepGreen)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "Continue",
                    tint = Color(0xFFF2FAF2)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenPreview() {
    SplashScreen(rememberNavController())
}
