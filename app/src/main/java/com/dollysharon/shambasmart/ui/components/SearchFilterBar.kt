package com.dollysharon.shambasmart.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchFilterBar(
    counties: List<String> = listOf("All counties","Nairobi","Kiambu","Machakos","Kajiado","Nakuru"),
    units: List<String> = listOf("Any","kg","90kg bag","crate","piece"),
    onApply: (query: String, county: String, unit: String) -> Unit
) {
    var q by remember { mutableStateOf("") }
    var county by remember { mutableStateOf(counties.first()) }
    var unit by remember { mutableStateOf(units.first()) }
    var countyExpanded by remember { mutableStateOf(false) }
    var unitExpanded by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = q, onValueChange = { q = it },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            placeholder = { Text("Search crop…") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            ExposedDropdownMenuBox(expanded = countyExpanded, onExpandedChange = { countyExpanded = it }) {
                OutlinedTextField(
                    value = county, onValueChange = {}, readOnly = true, label = { Text("County") },
                    modifier = Modifier.menuAnchor().weight(1f)
                )
                ExposedDropdownMenu(expanded = countyExpanded, onDismissRequest = { countyExpanded = false }) {
                    counties.forEach {
                        DropdownMenuItem(text = { Text(it) }, onClick = { county = it; countyExpanded = false })
                    }
                }
            }
            ExposedDropdownMenuBox(expanded = unitExpanded, onExpandedChange = { unitExpanded = it }) {
                OutlinedTextField(
                    value = unit, onValueChange = {}, readOnly = true, label = { Text("Unit") },
                    modifier = Modifier.menuAnchor().weight(1f)
                )
                ExposedDropdownMenu(expanded = unitExpanded, onDismissRequest = { unitExpanded = false }) {
                    units.forEach {
                        DropdownMenuItem(text = { Text(it) }, onClick = { unit = it; unitExpanded = false })
                    }
                }
            }
        }
        FilledTonalButton(
            onClick = { onApply(q.trim(), county, unit) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.FilterList, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text("Apply filters")
        }
    }
}

/* --- Preview to test quickly --- */
@Preview(showBackground = true, widthDp = 390)
@Composable
private fun SearchFilterBarPreview() {
    SearchFilterBar(onApply = { _, _, _ -> })
}
