package com.example.costofelcetricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CostOfElectricity()
        }
    }
}

@Composable
fun CostOfElectricity() {

    var consumption by remember { mutableStateOf<String>("") }
    var price by remember { mutableStateOf<Float>(25f) }
    var checked by remember { mutableStateOf<Boolean>(false) }

    val consumptionNumber = consumption.toDoubleOrNull() ?: 0.0
    val priceNumber = price.roundToInt() / 100.0

    val vat = if (checked) 1.10 else 1.24

    val payment = consumptionNumber * priceNumber * vat

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .safeDrawingPadding()
    ) {

        Text("Cost of electricity")

        OutlinedTextField(
            value = consumption,
            onValueChange = { consumption = it },
            label = { Text("Consumption in kWh") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Price/kWh $priceNumber")

        Slider(
            value = price,
            onValueChange = { price = it },
            valueRange = 0f..100f
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it }
            )

            Text("VAT 10%")
        }

        Surface(
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = String.format(Locale.getDefault(), "%.2f €", payment),
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}
