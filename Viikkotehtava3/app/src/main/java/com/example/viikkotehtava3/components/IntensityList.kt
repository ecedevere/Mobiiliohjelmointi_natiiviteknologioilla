package com.example.viikkotehtava3.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.viikkotehtava3.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntensityList(onClick: (Float) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val lightText = stringResource(R.string.light)
    var selected by remember { mutableStateOf(lightText) }
    val items = listOf(stringResource(R.string.light),
        stringResource(R.string.usual), stringResource(R.string.moderate),
        stringResource(R.string.hard), stringResource(R.string.very_hard)
    )

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = {
            expanded = it
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            readOnly = true,
            label = {
                Text(stringResource(R.string.select_intensity))
            },
            value = selected,
            onValueChange = {selected = it},
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, enabled = true),
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
            }
        ) {
            items.forEach { item ->
                val intensity: Float = when (item) {
                    stringResource(R.string.light) -> 1.3f
                    stringResource(R.string.usual) -> 1.5f
                    stringResource(R.string.moderate) -> 1.7f
                    stringResource(R.string.hard) -> 2f
                    stringResource(R.string.very_hard) -> 2.2f
                    else -> 0.0f
                }
                DropdownMenuItem(
                    text = {
                        Text(item)
                    },
                    onClick = {
                        onClick(intensity)
                        selected = item
                        expanded = false
                    },
                )
            }
        }
    }
}
