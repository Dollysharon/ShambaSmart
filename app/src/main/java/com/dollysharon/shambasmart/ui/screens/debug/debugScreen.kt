@file:OptIn(ExperimentalMaterial3Api::class)

package com.dollysharon.shambasmart.ui.screens.debug

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dollysharon.shambasmart.ui.session.SessionManager
import kotlinx.coroutines.launch

@Composable
fun DebugScreen() {
    val ctx = LocalContext.current
    val session = remember { SessionManager(ctx) }
    val scope = rememberCoroutineScope()

    // DataStore values
    val userId by session.userIdFlow.collectAsState(initial = null)
    val role   by session.roleFlow.collectAsState(initial = null)
    val name   by session.nameFlow.collectAsState(initial = null)

    // Editable fields bound to current values
    var inputUserId by remember(userId) { mutableStateOf(TextFieldValue(userId ?: "")) }
    var inputName   by remember(name)   { mutableStateOf(TextFieldValue(name ?: "")) }

    val roles = listOf("BUYER", "SELLER", "BOTH")
    var expanded by remember { mutableStateOf(false) }
    var selectedRole by remember(role) { mutableStateOf(role ?: "BUYER") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Session Debug") },
                actions = { Icon(Icons.Default.BugReport, contentDescription = null) }
            )
        }
    ) { inner ->
        Column(
            Modifier.padding(inner).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("CURRENT (from DataStore)", style = MaterialTheme.typography.titleSmall)
            Text("userId : ${userId ?: "(null)"}")
            Text("role   : ${role ?: "(null)"}")
            Text("name   : ${name ?: "(null)"}")

            Divider(Modifier.padding(vertical = 8.dp))

            Text("EDIT VALUES", style = MaterialTheme.typography.titleSmall)
            OutlinedTextField(
                value = inputUserId,
                onValueChange = { inputUserId = it },
                label = { Text("User ID") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = inputName,
                onValueChange = { inputName = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedRole,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Role") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    roles.forEach { r ->
                        DropdownMenuItem(text = { Text(r) }, onClick = { selectedRole = r; expanded = false })
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = {
                    scope.launch {
                        val id  = inputUserId.text.ifBlank { "debug-user" }
                        val nm  = inputName.text.ifBlank { "Mkulima" }
                        val ro  = selectedRole.ifBlank { "BUYER" }
                        session.setSession(userId = id, role = ro, name = nm)
                    }
                }) { Text("Save") }

                OutlinedButton(onClick = {
                    inputUserId = TextFieldValue(userId ?: "")
                    inputName   = TextFieldValue(name ?: "")
                    selectedRole = role ?: "BUYER"
                }) { Text("Refresh") }

                OutlinedButton(onClick = { scope.launch { session.clear() } }) {
                    Text("Clear session")
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(onClick = {
                    scope.launch { session.setSession("buyer-123", "BUYER", "Buyer Demo") }
                }) { Text("Set BUYER") }
                OutlinedButton(onClick = {
                    scope.launch { session.setSession("seller-123", "SELLER", "Seller Demo") }
                }) { Text("Set SELLER") }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 760)
@Composable
private fun DebugScreenPreview() {
    com.dollysharon.shambasmart.ui.theme.SmartShambaTheme {
        DebugScreen()
    }
}
