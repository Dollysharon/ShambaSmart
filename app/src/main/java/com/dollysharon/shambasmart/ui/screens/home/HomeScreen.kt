package com.dollysharon.shambasmart.ui.screens.home

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.dollysharon.shambasmart.navigation.*
import com.dollysharon.shambasmart.ui.session.SessionManager

/* ---- Brand palette to match your mockup ---- */
private val DarkGreen   = Color(0xFF0F3D2E)   // header
private val BrandYellow = Color(0xFFFFD469)   // app name
private val Cream       = Color(0xFFFFF7E3)   // background
private val TileYellow  = Color(0xFFFFF0B8)   // tiles
private val DeepGreen   = Color(0xFF166534)   // accents

/* ---- Role helpers (string -> flags) ---- */
private fun String?.isSeller() = this?.uppercase() == "SELLER" || this?.uppercase() == "BOTH"
private fun String?.isBuyer()  = this?.uppercase() != "SELLER" // BUYER or BOTH

/* ---- Tile model ---- */
private data class HomeTile(
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val route: String
)

/* ---- Safe navigate (prevents crashes if route missing) ---- */
private fun NavController.safeNavigateIfExists(route: String, ctx: Context) {
    val exists = try { graph.findNode(route) != null } catch (_: Throwable) { false }
    if (exists) navigate(route) else Toast.makeText(ctx, "Coming soon", Toast.LENGTH_SHORT).show()
}

/* ---- Toggle: redirect sellers to their landing after login ---- */
private const val AUTO_REDIRECT_AFTER_LOGIN = true

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val ctx = LocalContext.current
    val session = remember { SessionManager(ctx) }

    // ✅ Default role to BUYER so UI never spins
    val roleStr by session.roleFlow.collectAsState(initial = "BUYER")

    // (Optional) redirect sellers who just logged in to seller landing (e.g., My Listings)
    var didRedirect by remember { mutableStateOf(false) }
    LaunchedEffect(roleStr) {
        if (AUTO_REDIRECT_AFTER_LOGIN && !didRedirect && roleStr.isSeller()) {
            didRedirect = true
            // Land on seller dashboard and clear login from back stack if coming from it
            navController.navigate(ROUT_MY_LISTINGS) {
                popUpTo(ROUT_HOME) { inclusive = true }
                launchSingleTop = true
            }
        }
    }
// HomeScreen.kt, TopAppBar actions { ... }
    IconButton(onClick = { navController.navigate(ROUT_DEBUG) }) {
        Icon(Icons.Default.BugReport, contentDescription = "Debug")
    }

    /* Build tiles based on role. Common tiles appear for everyone. */
    val tiles = remember(roleStr) {
        buildList {
            // Common
            add(HomeTile("Crop Tips",     Icons.Default.Eco,          ROUT_TIPS))
            add(HomeTile("Market Prices", Icons.Default.TrendingUp,   ROUT_PRICES))
            add(HomeTile("Weather",       Icons.Default.WbSunny,      ROUT_WEATHER))
            add(HomeTile("Notifications", Icons.Default.Notifications, ROUT_NOTIFICATIONS))

            // Buyer-only
            if (roleStr.isBuyer()) {
                add(HomeTile("Marketplace", Icons.Default.ShoppingCart, ROUT_MARKETPLACE))
                add(HomeTile("Orders",      Icons.Default.Inventory2,   ROUT_ORDERS))
            }

            // Seller-only
            if (roleStr.isSeller()) {
                add(HomeTile("Sell Produce", Icons.Default.Add, ROUT_CREATE_LISTING))
                // If you also want My Listings on the home grid, uncomment:
                // add(HomeTile("My Listings", Icons.Default.Inventory2, ROUT_MY_LISTINGS))
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "SmartShamba",
                        color = BrandYellow,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 22.sp
                    )
                },
                actions = {
                    /* Small round avatar → Profile */
                    Surface(color = TileYellow, shape = CircleShape) {
                        IconButton(onClick = { navController.safeNavigateIfExists(ROUT_PROFILE, ctx) }) {
                            Icon(Icons.Default.Person, contentDescription = "Profile", tint = DeepGreen)
                        }
                    }
                    Spacer(Modifier.width(8.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkGreen)
            )
        },
        floatingActionButton = {
            // Show FAB only for sellers (quick create listing)
            if (roleStr.isSeller()) {
                FloatingActionButton(
                    onClick = { navController.safeNavigateIfExists(ROUT_CREATE_LISTING, ctx) },
                    containerColor = DeepGreen,
                    contentColor = Color.White
                ) { Icon(Icons.Default.Add, contentDescription = "Create Listing") }
            }
        }
    ) { inner ->
        Column(
            modifier = Modifier
                .padding(inner)
                .fillMaxSize()
                .background(Cream)
                .padding(16.dp)
        ) {
            /* Greeting card */
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(22.dp),
                tonalElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(horizontal = 18.dp, vertical = 20.dp)) {
                    Text("Habari, Mkulima!", color = DarkGreen, fontWeight = FontWeight.ExtraBold, fontSize = 28.sp)
                    Spacer(Modifier.height(6.dp))
                    Text("Pick one to continue.", color = Color(0xFF4A5A53))
                }
            }

            Spacer(Modifier.height(16.dp))

            /* Grid of tiles (buyer &/or seller depending on role) */
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(tiles) { tile ->
                    ElevatedCard(
                        onClick = { navController.safeNavigateIfExists(tile.route, ctx) },
                        colors = CardDefaults.elevatedCardColors(containerColor = TileYellow),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(tile.icon, contentDescription = tile.title, tint = DeepGreen)
                            Spacer(Modifier.height(8.dp))
                            Text(tile.title, fontWeight = FontWeight.SemiBold, color = DarkGreen)
                        }
                    }
                }
            }
        }
    }
}

/* ---- Preview (no Nav graph here; just UI) ---- */
@Preview(showBackground = true, widthDp = 390, heightDp = 780)
@Composable
private fun HomeScreenPreview() {
    HomeScreen(rememberNavController())
}
