@file:OptIn(ExperimentalMaterial3Api::class)
package com.dollysharon.shambasmart.ui.screens.profile

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.dollysharon.shambasmart.ui.session.SessionManager
import com.dollysharon.shambasmart.ui.session.UserRole
import com.dollysharon.shambasmart.ui.session.toUserRole
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.dollysharon.shambasmart.navigation.*
import com.dollysharon.shambasmart.ui.theme.SmartShambaTheme

@Composable
fun ProfileScreen(navController: NavController) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val session = remember { SessionManager(ctx) }

    // Flows are nullable -> these are String?
    val roleStr by session.roleFlow.collectAsState(initial = "BUYER")
    val nameStr by session.nameFlow.collectAsState(initial = "Mkulima")

    // ✅ Make it non-null once and reuse
    val nameClean = remember(nameStr) { nameStr ?: "Mkulima" }

    val role = roleStr.toUserRole()
    val cs = MaterialTheme.colorScheme
    val shapes = MaterialTheme.shapes

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile", color = cs.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = cs.primary),
                actions = {
                    AssistChip(
                        onClick = {},
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = cs.surfaceVariant,
                            labelColor = cs.primary
                        ),
                        label = { Text(role.name) }
                    )
                }
            )
        },
        containerColor = cs.background
    ) { inner ->
        val baseMod = Modifier
            .padding(inner)
            .fillMaxSize()
            .background(cs.background)

        when (role) {
            UserRole.SELLER, UserRole.BOTH -> {
                SellerProfileContent(
                    name = nameClean, // ✅ now non-null
                    onMyListings    = { navController.navigate(ROUT_MY_LISTINGS) },
                    onCreateListing = { navController.navigate(ROUT_CREATE_LISTING) },
                    onOrderRequests = { navController.navigate(ROUT_orderrequest) },
                    onPayouts       = { Toast.makeText(ctx, "Payouts coming soon", Toast.LENGTH_SHORT).show() },
                    onSettings      = { navController.navigate(ROUT_SETTINGS) },
                    onLogout        = {
                        CoroutineScope(Dispatchers.IO).launch { session.clear() }
                        navController.navigate(ROUT_LOGIN) { popUpTo(0) }
                    },
                    modifier = baseMod,
                    cardShape = shapes.medium
                )
            }
            else -> {
                BuyerProfileContent(
                    name = nameClean, // ✅ now non-null
                    onOrders        = { navController.navigate(ROUT_ORDERS) },
                    onSaved         = { navController.navigate(ROUT_SAVED) },
                    onNotifications = { navController.navigate(ROUT_NOTIFICATIONS) },
                    onSettings      = { navController.navigate(ROUT_SETTINGS) },
                    onLogout        = {
                        CoroutineScope(Dispatchers.IO).launch { session.clear() }
                        navController.navigate(ROUT_LOGIN) { popUpTo(0) }
                    },
                    modifier = baseMod,
                    cardShape = shapes.medium
                )
            }
        }
    }
}

/* ---------------- Buyer content ---------------- */

@Composable
private fun BuyerProfileContent(
    name: String,
    onOrders: () -> Unit,
    onSaved: () -> Unit,
    onNotifications: () -> Unit,
    onSettings: () -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier,
    cardShape: androidx.compose.foundation.shape.CornerBasedShape = MaterialTheme.shapes.medium
) {
    val cs = MaterialTheme.colorScheme
    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { HeaderCard(name = name, subtitle = "Buyer account", shape = cardShape) }
        item { ActionCard("My Orders", "Track your purchases", Icons.Filled.ReceiptLong, onOrders, cardShape) }
        item { ActionCard("Saved", "Your saved listings", Icons.Filled.FavoriteBorder, onSaved, cardShape) }
        item { ActionCard("Notifications", "Alerts and updates", Icons.Filled.Notifications, onNotifications, cardShape) }
        item { ActionCard("Settings", "Units, language, county", Icons.Filled.Settings, onSettings, cardShape) }
        item {
            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = cs.primary),
                border = BorderStroke(1.dp, cs.outline)
            ) { Text("Logout") }
        }
        item { Spacer(Modifier.height(12.dp)) }
    }
}

/* ---------------- Seller content ---------------- */

@Composable
private fun SellerProfileContent(
    name: String,
    onMyListings: () -> Unit,
    onCreateListing: () -> Unit,
    onOrderRequests: () -> Unit,
    onPayouts: () -> Unit,
    onSettings: () -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier,
    cardShape: androidx.compose.foundation.shape.CornerBasedShape = MaterialTheme.shapes.medium
) {
    val cs = MaterialTheme.colorScheme
    LazyColumn(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { HeaderCard(name = name, subtitle = "Seller account", shape = cardShape) }
        item { ActionCard("My Listings", "Manage your inventory", Icons.Filled.List, onMyListings, cardShape) }
        item { ActionCard("Create Listing", "Post produce for sale", Icons.Filled.AddCircleOutline, onCreateListing, cardShape) }
        item { ActionCard("Order Requests", "Buyer requests & offers", Icons.Filled.Inbox, onOrderRequests, cardShape) }
        item { ActionCard("Payouts", "Payments & bank details", Icons.Filled.AccountBalanceWallet, onPayouts, cardShape) }
        item { ActionCard("Settings", "Store info, preferences", Icons.Filled.Settings, onSettings, cardShape) }
        item {
            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = cs.primary),
                border = BorderStroke(1.dp, cs.outline)
            ) { Text("Logout") }
        }
        item { Spacer(Modifier.height(12.dp)) }
    }
}

/* ---------------- Reusable bits ---------------- */

@Composable
private fun HeaderCard(
    name: String,
    subtitle: String,
    shape: androidx.compose.foundation.shape.CornerBasedShape = MaterialTheme.shapes.medium
) {
    val cs = MaterialTheme.colorScheme
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(containerColor = cs.surfaceVariant),
        shape = shape
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(cs.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Person, contentDescription = null, tint = cs.onPrimaryContainer)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = cs.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun ActionCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    shape: androidx.compose.foundation.shape.CornerBasedShape = MaterialTheme.shapes.medium
) {
    val cs = MaterialTheme.colorScheme
    ElevatedCard(
        onClick = onClick,
        colors = CardDefaults.elevatedCardColors(containerColor = cs.surfaceVariant),
        shape = shape
    ) {
        ListItem(
            leadingContent = { Icon(icon, contentDescription = null, tint = cs.primary) },
            headlineContent = { Text(title) },
            supportingContent = { Text(subtitle, color = cs.onSurfaceVariant) },
            trailingContent = { Icon(Icons.Filled.ChevronRight, contentDescription = null, tint = cs.onSurfaceVariant) }
        )
    }
}

/* ---------------- Previews ---------------- */

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
private fun BuyerProfilePreview() {
    SmartShambaTheme {
        BuyerProfileContent(
            name = "Jane",
            onOrders = {}, onSaved = {}, onNotifications = {}, onSettings = {}, onLogout = {}
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
private fun SellerProfilePreview() {
    SmartShambaTheme {
        SellerProfileContent(
            name = "John",
            onMyListings = {}, onCreateListing = {}, onOrderRequests = {}, onPayouts = {},
            onSettings = {}, onLogout = {}
        )
    }
}
