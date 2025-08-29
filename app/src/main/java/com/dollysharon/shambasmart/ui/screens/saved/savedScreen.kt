package com.dollysharon.shambasmart.ui.screens.saved


import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedScreen(navController: NavController) {
    Scaffold(
        topBar = {TopAppBar(title = { Text("Saved") }) }
    ) { inner ->
        Text(
            "Your saved listings will appear here.",
            modifier = Modifier.padding(inner).padding(16.dp)
        )
    }
}
