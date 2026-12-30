package com.example.kevwatch.screens

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kevwatch.components.MainTopAppBar
import com.example.kevwatch.components.VulnerabilityItem
import com.example.kevwatch.viewmodels.VulnerabilityViewModel

@Composable
fun MainScreen(navController: NavController, viewModel: VulnerabilityViewModel = viewModel()) {

    var all by rememberSaveable { mutableStateOf(true) }
    var isUsedByRW by rememberSaveable { mutableStateOf(false) }
    var query by rememberSaveable {mutableStateOf("") }
    val uiState by viewModel.uiState.collectAsState()

    // get today's date
    val dateToday = Calendar.getInstance()
    // go 3 days back = add minus 3 days
    dateToday.add(Calendar.DAY_OF_YEAR, -3)
    val format = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    val threeDaysAgo = format.format(dateToday.time)

    var filteredList = uiState.vulnerabilities

    if (!all) {
        filteredList = filteredList.filter {
            it.dateAdded >= threeDaysAgo
        }
    }

    if (isUsedByRW) {
        filteredList = filteredList.filter { it.knownRansomwareCampaignUse == "Known" }
    }

    if (query != ""){
        filteredList = filteredList.filter {
                    it.vendorProject.contains(query, ignoreCase = true) ||
                    it.product.contains(query, ignoreCase = true) ||
                    it.cveID.contains(query, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            MainTopAppBar("KEV Watch", navController)
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator()
            } else if (uiState.errorMessage != null) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = uiState.errorMessage ?: "Unknown error"
                    )
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // MAYBE OWN COMPONENT ?
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            modifier = Modifier.weight(1f),
                            value = query,
                            onValueChange = {query = it},
                            label = {
                                Text(
                                    text = "Search..."
                                )
                            },
                            singleLine = true
                        )
                        Button(
                            onClick = {}
                        ) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search"
                            )
                        }
                    }
                    // MAYBE OWN COMPONENT ?
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = all,
                                    onClick = {
                                        all = true
                                    }
                                )
                                Text("All")
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = !all,
                                    onClick = {
                                        all = false
                                    }
                                )
                                Text("Last 3 days")
                            }
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isUsedByRW,
                                onCheckedChange = { isUsedByRW = it }
                            )
                            Text("Only ransomware")
                        }

                    }
                    // THE LIST
                    if (filteredList.isEmpty()) {
                        Text(
                            text = "No results"
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(filteredList) { vulnerability ->
                                VulnerabilityItem(vulnerability = vulnerability)

                            }
                        }
                    }
                }
            }
        }
    }
}

