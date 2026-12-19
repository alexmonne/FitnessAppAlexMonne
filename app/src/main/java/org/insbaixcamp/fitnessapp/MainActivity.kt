package org.insbaixcamp.fitnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.insbaixcamp.fitnessapp.ui.screen.EditProfileScreen
import org.insbaixcamp.fitnessapp.ui.screen.ProfileScreen
import org.insbaixcamp.fitnessapp.ui.vm.TrainingScreen
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme
import java.time.temporal.ValueRange
import androidx.compose.foundation.layout.Box
import java.util.Date

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitnessAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                    TrainingScreen()
                }
            }
            }
        }
    }
}

@Composable
fun FitnesApp(){
    var nom:String by remember { mutableStateOf(value = "Laia Soler") }
    var email:String by remember {mutableStateOf(value = "laia.soler@exemple.com") }
    var dataNaixement:Long by remember { mutableStateOf(value = 946684800000) }
    var genere:String by remember {mutableStateOf(value = "Dona")}
    var editant:Boolean by remember { mutableStateOf(value = false) }
    var pes:Double by remember { mutableStateOf(value = 60.0) }
    var pesObjectiu: Double by remember { mutableStateOf(50.0) }
    var alcada:Int by remember { mutableStateOf(value = 190)}
    var objectiu:String by remember { mutableStateOf(value = "Ganar massa muscular")}

        if(editant) {
        EditProfileScreen(nom, email, dataNaixement, genere, pes, pesObjectiu, alcada, objectiu, onGuardar = {
            nNom, nEmail, nData, nGenere, nPes, nPesObj, nAlcada ->
            nom = nNom
            email = nEmail
            dataNaixement = nData
            genere = nGenere
            pes = nPes
            pesObjectiu = nPesObj
            alcada = nAlcada

            editant=false}
        )
    }else{
        ProfileScreen(nom, email, dataNaixement, genere, pes, alcada, objectiu, onEditar = {editant=true} )
    }
}
@Preview(showBackground = true)
@Composable
fun FitnessAppPreview() {
    FitnessAppTheme {
        TrainingScreen();
    }
}

