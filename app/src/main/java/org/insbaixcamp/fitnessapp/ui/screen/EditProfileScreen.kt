package org.insbaixcamp.fitnessapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.TextField
import org.insbaixcamp.fitnessapp.R
import org.insbaixcamp.fitnessapp.ui.component.CalendariPicker
import org.insbaixcamp.fitnessapp.ui.component.MenuDesplegable

@Composable
fun EditProfileScreen(
    nom:String,
    email:String,
    dataNaixement:Long,
    genere:String,
    pes: Double,
    pesObjectiu: Double,
    alcada:Int,
    objectiu: String,
    onGuardar:( nom: String, email: String, dataNaixement: Long, genere: String, pes: Double, pesObjectiu: Double, alcada: Int
            )->Unit
)
{
    var nomNou: String by remember {mutableStateOf(value = nom)}
    var emailNou: String by remember {mutableStateOf(value = email)}
    var dataNaixementNou: Long by remember {mutableStateOf(value = dataNaixement)}
    var genereNou: String by remember {mutableStateOf(value = genere)}
    var alcadaNou: Int by remember {mutableStateOf(value = alcada)}
    var pesNou: Double by remember {mutableStateOf(value = pes)}
    var pesObjectiu: Double by remember { mutableStateOf(value = pesObjectiu) }
    var opcionsGenere = listOf("Masculi", "Femeni", "Prefereixo no dir")
    var opcionsObjectiu = listOf("Perdre pes", "Guanyar massa muscular", "Manteniment")


    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().padding(all = 16.dp)) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = null,
                modifier = Modifier.size(100.dp)
                    .clip(CircleShape)
                    .background(Color.Gray)
            )
            Column() {
                Button(onClick = {}) { Text("Canviar foto") }
                Button(onClick = {}) { Text("Eliminar foto") }
            }
        }
        Text("Dades personals")
        OutlinedTextField(
            value = nomNou,
            onValueChange = { nomNou = it },
            label = { Text("Nom complet") },
            modifier = Modifier.padding(all = 7.dp).fillMaxWidth()
        )

        OutlinedTextField(
            value = emailNou,
            onValueChange = { emailNou = it },
            label = { Text("Email") },
            modifier = Modifier.padding(all = 7.dp)
        )

        CalendariPicker(
            label = "Data de naixement",
            selectedDateMillis = dataNaixementNou,
            onDateSelected = { dataNaixementNou = it },
            modifier = Modifier
                .padding(7.dp)
                .fillMaxWidth()
        )

        MenuDesplegable(
            label = "Genere",
            opcions = opcionsGenere,
            valorSeleccionat = genereNou,
            onValorSeleccionat = { genereNou = it },
            modifier = Modifier.padding(all = 7.dp).fillMaxWidth()
        )
        Text("Dades fisiques")
        Row(Modifier.padding(8.dp)) {
            OutlinedTextField(
                value = alcadaNou.toString(),
                onValueChange = { alcadaNou = it.toInt() },
                label = { Text("Alçada") },
                modifier = Modifier.weight(1f),
            )
            OutlinedTextField(
                value = pesNou.toString(),
                onValueChange = { pesNou = it.toDouble() },
                label = { Text("Pes") },
                modifier = Modifier.weight(1f).padding(start = 7.dp, end = 7.dp),

                )
            OutlinedTextField(
                value = pesObjectiu.toString(),
                onValueChange = { pesObjectiu = it.toDouble() },
                label = { Text("Pes objectiu") },
                modifier = Modifier.weight(1f),
                )
        }
        Button(
            onClick = {
                onGuardar(
                    nomNou,
                    emailNou,
                    dataNaixementNou,
                    genereNou,
                    pesNou,
                    pesObjectiu,
                    alcadaNou
                )
            },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        )
        {
            Text("Guardar els canvis")
         }
    }
}