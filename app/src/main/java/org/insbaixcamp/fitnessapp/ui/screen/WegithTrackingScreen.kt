package org.insbaixcamp.fitnessapp.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.insbaixcamp.fitnessapp.data.WeightTracking
import org.insbaixcamp.fitnessapp.tools.CalculadoraIMC
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme

@Composable
fun WeightTrackingScreen(pes: Double, pesObjectiu: Double, alcada: Int) {
    val listPes = remember { mutableStateListOf<WeightTracking>() }
    var textoInput by remember { mutableStateOf(pes.toString()) }
    var pesActual by remember { mutableStateOf(pes) }

    Column(Modifier.fillMaxHeight()) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(4.dp)
                .wrapContentHeight()
        ) {
            Card(
                Modifier
                    .padding(4.dp)
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .padding(4.dp)
                        .wrapContentHeight()
                ) {
                    Text("Pes actual")
                    Text("$pesActual Kg", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
            Card(
                Modifier
                    .padding(4.dp)
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .padding(8.dp)
                        .wrapContentHeight()
                ) {
                    Text("Pes objectiu")
                    Text("$pesObjectiu Kg", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
            Card(
                Modifier
                    .padding(4.dp)
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .padding(4.dp)
                        .wrapContentHeight()
                ) {
                    Text("IMC")
                    val imc = CalculadoraIMC.calcularIMC(pesActual, alcada)
                    Text("$imc ", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        Text(
            text = "Registrar un nou pes",
            Modifier.padding(top = 16.dp)
        )
        OutlinedTextField(
            label = { Text(text = "Nou pes kg") },
            onValueChange = { textoInput = it },
            value = textoInput,
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        )
        Button(
            onClick = {
                val data = System.currentTimeMillis()
                pesActual = textoInput.toDoubleOrNull() ?: pesActual
                listPes.add(WeightTracking(pesActual, data))
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Text(text = "Guardar pes")
        }
        Text(
            text = "Evolució del pes",
            Modifier.padding(top = 16.dp, start = 8.dp)
        )
        Card(modifier = Modifier.padding(8.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )
        }
        Text(
            text = "Ultims registres",
            Modifier.padding(top = 16.dp, start = 8.dp)
        )
        LazyColumn(Modifier.fillMaxWidth()) {
            items(listPes.size) {

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrackingScreenPreview() {
    FitnessAppTheme {
        WeightTrackingScreen(
            pes = 70.0,
            pesObjectiu = 60.0,
            alcada = 170
        )
    }
}