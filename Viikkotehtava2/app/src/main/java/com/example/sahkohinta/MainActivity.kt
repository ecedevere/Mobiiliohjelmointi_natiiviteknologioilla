package com.example.sahkohinta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sahkohinta.ui.theme.SahkohintaTheme
import kotlin.math.ceil

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SahkohintaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CalcElectricity(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CalcElectricity (modifier: Modifier = Modifier) {
    var inputFromUser by remember { mutableStateOf("") }
    var price by remember { mutableFloatStateOf(0f) }
    var selected by remember {mutableStateOf(false)}

    val kwh = inputFromUser.toDoubleOrNull() ?: 0.0
    val vatMultiplier = if (selected) 1.10 else 1.24
    val priceCents = ceil(price * 100.0)
    val finalPrice = priceCents/100 * kwh * vatMultiplier

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text (
            text = stringResource(R.string.cost_of_electricity),
            fontSize = 24.sp
        )
        OutlinedTextField (
            value = inputFromUser,
            onValueChange = {inputFromUser = it},
            label = {
                Text(
                    stringResource(R.string.consumption_in_kwh)
                )
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Text (
            text = stringResource(R.string.price_kwh, "%.2f".format(priceCents / 100))
        )
        Slider (
            value = price,
            onValueChange = { price = it },
            valueRange = 0f..1f
        )
        Row (
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox (
                checked = selected,
                onCheckedChange = {selected = it}
            )
            Text (
                text = stringResource(R.string.vat_10)
            )
        }
        Surface (
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text (
                text = stringResource(R.string.final_price_formatted, "%.0f".format(finalPrice)),
                modifier = Modifier.padding(8.dp)
            )
        }

    }
}


