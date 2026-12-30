package com.example.kevwatch.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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

    var all by remember { mutableStateOf(true) }
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            MainTopAppBar("KEV Watch", navController)
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // MAYBE OWN COMPONENT ?
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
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
            // THE LIST
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(uiState.vulnerabilities) { vulnerability ->
                    VulnerabilityItem(vulnerability = vulnerability)

                }
            }
        }
    }
}

