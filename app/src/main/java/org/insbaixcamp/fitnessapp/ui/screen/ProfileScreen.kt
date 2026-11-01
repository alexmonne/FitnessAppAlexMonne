package org.insbaixcamp.fitnessapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import java.text.SimpleDateFormat
import androidx.compose.ui.unit.dp
import java.util.Date
import java.util.Locale
import androidx.compose.ui.unit.sp
import org.insbaixcamp.fitnessapp.R
import java.util.Calendar



@Composable
fun ProfileScreen(
    nom:String,
    email:String,
    dataNaixement:Long,
    genere:String,
    pes: Double,
    alcada:Int,
    objectiu: String,
    onEditar: ()->Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_foreground),
                contentDescription = null,
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(Color.Gray)
            )
            Text(
                text = nom,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 16.dp)
            )
            Text(
                text = email,
                fontSize = 16.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        Spacer(modifier = Modifier.padding(16.dp))

        Card(modifier = Modifier.padding(horizontal = 16.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {

                Column(modifier = Modifier.padding(12.dp).weight(1f)) {
                    Text("Edat", fontSize = 14.sp, color = Color.Gray)
                    val data = SimpleDateFormat("12", Locale.getDefault())
                    val dataFormatada = data.format(Date(dataNaixement))
                    Text(dataFormatada, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
                Column(modifier = Modifier.padding(12.dp).weight(1f)) {
                    Text("Genere", fontSize = 14.sp, color = Color.Gray)
                    Text(genere, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
                Column(modifier = Modifier.padding(12.dp).weight(1f)) {
                    Text("Alçada", fontSize = 14.sp, color = Color.Gray)
                    Text("$alcada cm", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                Column(modifier = Modifier.padding(12.dp).weight(1f)) {
                    Text("Pes", fontSize = 14.sp, color = Color.Gray)
                    Text("${pes.toInt()} kg", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.padding(12.dp))

        Text(
            text = "Objectiu",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Card(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).fillMaxWidth()) {
            Text(
                text = objectiu,
                fontSize = 16.sp,
                modifier = Modifier.padding(16.dp)
            )
        }
            Column(Modifier.fillMaxWidth(), horizontalAlignment =  Alignment.End ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = null,
                    modifier = Modifier
                        .size(63.dp)
                        .clickable(onClick = onEditar)
                )
            }
         }
    }

