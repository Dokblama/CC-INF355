package com.example.cc355inf22s74033

import androidx.compose.runtime.Composable

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.clearCompositionErrors
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cc355inf22s74033.ui.theme.CC355INF22S74033Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CC355INF22S74033Theme {

                Surface (modifier = Modifier.fillMaxSize()){
                    Rectangle()
                }
            }
        }
    }
}

@Composable
fun Rectangle (){

    var L by rememberSaveable { mutableStateOf(value = "") }
    var l by rememberSaveable { mutableStateOf(value = "") }
    var aire by rememberSaveable { mutableStateOf(value = "") }
    var perimetre by rememberSaveable { mutableStateOf(value = "") }
    var resultat by rememberSaveable { mutableStateOf(value = "") }


    var LError by rememberSaveable { mutableStateOf(value = false) }
    var lError by rememberSaveable { mutableStateOf(value = false) }

    Column(horizontalAlignment = Alignment.CenterHorizontally){
        Text(
            modifier = Modifier
                .padding(vertical = 40.dp),
            text = "RECTANGLE : AIRE ET PERIMETRE",
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
        )
        Spacer (modifier = Modifier.padding(vertical = 20.dp))
        TextField(
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .fillMaxWidth(1f)
                .padding(horizontal = 10.dp),
            onValueChange = {
                L = it

                if (it.isNotEmpty()){
                    LError = false

                }
            },
            isError = LError,
            value = L,
            label = {
                Text(
                    text = "Entrer la longueur"
                )
            }
        )
        if (LError){
            Text(
                text = "Veuillez entrer la longueur",
                color = MaterialTheme.colorScheme.error
            )
        }
        Spacer (modifier = Modifier.padding(vertical = 20.dp))

        TextField(
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .fillMaxWidth(1f)
                .padding(horizontal = 10.dp),
            onValueChange = {
                l = it

                if (it.isNotEmpty()){
                    lError = false

                }
            },
            isError = lError,
            value = l,
            label = {
                Text(
                    text = "Entrer la largeur"
                )
            }
        )
        if (lError){
            Text(
                text = "Veuillez entrer la largeur",
                color = MaterialTheme.colorScheme.error
            )
        }
        Spacer (modifier = Modifier.padding(vertical = 20.dp))
        Button(
            onClick = {
                
                if (L.isEmpty() || l.isEmpty()){
                    ""
                } else {

                    val long = L.toDouble()
                    val larg = l.toDouble()
                    val peri = 2 * (L.toDouble() + l.toDouble())
                    val air = (L.toDouble() * l.toDouble())

                    perimetre = "$peri"

                    aire = "$air"

                }


                if (L.isEmpty() && l.isEmpty()){
                    LError = true
                    lError = true
                } else if (L.isEmpty()){
                    LError = true
                } else if (l.isEmpty()){
                    lError = true
                } else {
                    //TODO
                }
            }
        ) {
            Text(
                text = "Calculer"
            )
        }
        Spacer (modifier = Modifier.padding(vertical = 20.dp))
        Button(
            onClick = {

            }
        ) {
            Text(
                    text = "Desactiver"
                )

        }
        Spacer (modifier = Modifier.padding(vertical = 10.dp))
        Text(
            text = "Le perimetre est : $perimetre et l'aire est : $aire"
        )

    }

}

@Preview
@Composable
fun RectanglePreview (){
    Surface(modifier = Modifier.fillMaxSize()){
        Rectangle()
    }
}





























































































































































//@Composable
//fun Interface (){
//
//    var a by rememberSaveable { mutableStateOf(value = "") }
//    var b by rememberSaveable { mutableStateOf(value = "") }
//    var add by rememberSaveable { mutableStateOf(value = "") }
//    var sous by rememberSaveable { mutableStateOf(value = "") }
//    var mul by rememberSaveable { mutableStateOf(value = "") }
//
//
//    var aError by rememberSaveable { mutableStateOf(value = false) }
//    var bError by rememberSaveable { mutableStateOf(value = false) }
//
//    Column (horizontalAlignment = Alignment.CenterHorizontally){
//        Text(
//            fontSize = 30.sp,
//            fontWeight = FontWeight.ExtraBold,
//            text = "OPERATION",
//            modifier = Modifier
//                .padding(vertical = 20.dp)
//        )
//        Spacer(modifier = Modifier.padding(vertical = 10.dp))
//        OutlinedTextField(
//            onValueChange = {
//                a = it
//
//                if (it.isNotEmpty()){
//                    aError = false
//                }
//            },
//            isError = aError,
//            value = a,
//            label = {
//                Text(
//                    modifier = Modifier
//                        .padding(horizontal = 75.dp),
//                    text = "Entrer le premier nombre"
//                )
//            },
//            modifier = Modifier
//                .fillMaxWidth(1f)
//                .padding(horizontal = 10.dp)
//
//        )
//        if (aError){
//            Text(
//                text = "Veuillez entrer ce nombre",
//                color = MaterialTheme.colorScheme.error
//            )
//        }
//        Spacer(modifier = Modifier.padding(vertical = 10.dp))
//        OutlinedTextField(
//            onValueChange = {
//                b = it
//
//                if (it.isNotEmpty()){
//                    bError = false
//                }
//            },
//            isError = bError,
//            value = b,
//            label = {
//                Text(
//                    modifier = Modifier
//                        .padding(horizontal = 60.dp),
//                    text = "Entrer le deuxième nombre"
//                )
//            },
//            modifier = Modifier
//                .fillMaxWidth(1f)
//                .padding(horizontal = 10.dp)
//
//        )
//        if (bError){
//            Text(
//                text = "Veuillez entrer ce nombre",
//                color = MaterialTheme.colorScheme.error
//            )
//        }
//        Spacer(modifier = Modifier.padding(vertical = 20.dp))
//
//        Row (){
//
//            Button(
//                onClick = {
//
//                    if(a.isEmpty() || b.isEmpty()){
//                        ""
//                    } else {
//                        val x = a.toDouble()
//                        val y = b.toDouble()
//                        val S = x + y
//                        add = "La somme est : $S"
//                    }
//
//
//
//                    if (a.isEmpty() && b.isEmpty()){
//                        aError = true
//                        bError = true
//                    } else if (a.isEmpty()){
//                        aError = true
//                    } else if (b.isEmpty()){
//                        bError = true
//                    } else {
//                        //TODO
//                    }
//                }
//            ) {
//                Text(
//                    text = "ADD"
//                )
//            }
//            Spacer(modifier = Modifier.padding(horizontal = 10.dp))
//            Button(
//                onClick = {
//
//                    if(a.isEmpty() || b.isEmpty()){
//                        ""
//                    } else {
//                        val x = a.toDouble()
//                        val y = b.toDouble()
//                        val Sous = x - y
//                        sous = "La soustracion nous donne : $Sous"
//                    }
//
//
//
//                    if (a.isEmpty() && b.isEmpty()){
//                        aError = true
//                        bError = true
//                    } else if (a.isEmpty()){
//                        aError = true
//                    } else if (b.isEmpty()){
//                        bError= true
//                    } else {
//                        //TODO
//                    }
//                }
//            ) {
//                Text(
//                    text = "SOUS"
//                )
//            }
//            Spacer(modifier = Modifier.padding(horizontal = 10.dp))
//            Button(
//                onClick = {
//
//                    if(a.isEmpty() || b.isEmpty()){
//                        ""
//                    } else {
//                        val x = a.toDouble()
//                        val y = b.toDouble()
//                        val Mul = x * y
//                        mul = "La multiplication nous donne : $Mul"
//                    }
//
//
//
//                    if (a.isEmpty() && b.isEmpty()){
//                        aError = true
//                        bError = true
//                    } else if (a.isEmpty()){
//                        aError = true
//                    } else if (b.isEmpty()){
//                        bError= true
//                    } else {
//                        //TODO
//                    }
//
//                }
//            ) {
//                Text(
//                    text = "MULTI"
//                )
//            }
//
//        }
//        Spacer(modifier = Modifier.padding(horizontal = 50.dp))
//        Text(
//            text = add
//        )
//        Text(
//            text = sous
//        )
//        Text(
//            text = mul
//        )
//
//    }
//
//}
//
//@Preview
//@Composable
//
//fun InterfacePreview(){
//    Surface (modifier = Modifier.fillMaxSize()){
//        Interface()
//    }
//}
//





//@Composable
//fun Interface (){
//
//    var hauteur by rememberSaveable { mutableStateOf(value = "") }
//    var base by rememberSaveable { mutableStateOf(value = "") }
//    var resultat by rememberSaveable { mutableStateOf(value = "") }
//
//    var hauteurError by rememberSaveable { mutableStateOf(value = false) }
//    var baseError by rememberSaveable { mutableStateOf(value = false) }
//
//    Column (horizontalAlignment = Alignment.CenterHorizontally){
//        Text(
//            modifier = Modifier
//                .padding(all = 20.dp),
//            text = "CALCUL DE L'AIRE D'UN TRIANCLE",
//            fontSize = 20.sp,
//            fontWeight = FontWeight.Bold
//        )
//        Spacer(
//            modifier = Modifier.padding(vertical = 10.dp)
//        )
//        OutlinedTextField(
//            modifier = Modifier
//                .fillMaxWidth(1f)
//                .padding(horizontal = 10.dp),
//            onValueChange = {
//                hauteur = it
//
//                if (it.isNotEmpty()){
//                    hauteurError = false
//
//                }
//            },
//            value = hauteur,
//            isError = hauteurError,
//            label = {
//                Text(
//                    modifier = Modifier.padding(horizontal = 100.dp),
//                    text = "Saisir la hauteur"
//                )
//            }
//
//        )
//        if (hauteurError){
//            Text(
//                text = "Veuillez entrer la hauteur",
//                color = MaterialTheme.colorScheme.error
//            )
//        }
//        Spacer(
//            modifier = Modifier.padding(vertical = 10.dp)
//        )
//        OutlinedTextField(
//            modifier = Modifier
//                .fillMaxWidth(1f)
//                .padding(horizontal = 10.dp),
//            onValueChange = {
//                base = it
//
//                if (it.isNotEmpty()){
//                    baseError = false
//                }
//            },
//            isError = baseError,
//            value = base,
//            label = {
//                Text(
//                    modifier = Modifier.padding(horizontal = 110.dp),
//                    text = "Saisir la base"
//                )
//            }
//
//        )
//        if (baseError){
//            Text(
//                text = "Veuillez entrer la base",
//                color = MaterialTheme.colorScheme.error
//            )
//        }
//        Spacer(
//            modifier = Modifier.padding(vertical = 10.dp)
//        )
//        Button(
//            onClick = {
//
//                if(hauteur.isEmpty() || base.isEmpty()){
//                    "Veuillez remplir tous les champs"
//                } else {
//                    val b = base.toDouble()
//                    val h = hauteur.toDouble()
//                    val aire = (b*h)/2
//                    resultat = "Aire du triangle est : $aire"
//                }
//
//
//
//
//                if (hauteur.isEmpty() && base.isEmpty()) {
//
//                    hauteurError = true
//                    baseError = true
//                } else if (hauteur.isEmpty()){
//                    hauteurError = true
//                } else if (base.isEmpty()){
//                    baseError = true
//                } else {
//                    //TODO
//                }
//            }
//        ) {
//            Text(
//                text = "Calculer l'aire"
//            )
//        }
//        Spacer(
//            modifier = Modifier.padding(vertical = 10.dp)
//        )
//        Text(
//            text = resultat
//        )
//
//    }
//
//}
//
//
//@Preview
//@Composable
//
//fun InterfacePreview (){
//
//    Surface (modifier = Modifier.fillMaxSize()){
//        Interface()
//    }
//}
//



//fun Jour (jour : String) : String {
//
//    return when (jour.lowercase()){
//        "Lundi" -> "Lundi : début de semaine"
//        "Mardi" -> "Mardi : deuxième jour de la semaine"
//        "Mercredi" -> "Mercredi : troisième jour de la semaine"
//        "Jeudi" -> "Jeudi : quatrième jour de la semaine"
//        "Vendredi" -> "Vendredi : cinqième jour de la semaine"
//        "Samedi" -> "Samedi : sixième jour de la semaine"
//        "Dimanche" -> "Dimanche : fin de la semaine"
//
//        else -> "Jour invalide"
//
//    }
//}
//
//@Composable
//fun Main() {
//    print("Entrer un jour de la semaine :")
//    val jour = readLine()
//    println(Jour(jour="Entrer un jour"))
//}
//
//@Preview
//@Composable
//
//fun MainPreview(){
//
//    Surface (modifier = Modifier.fillMaxSize()){
//        Main()
//    }
//
//}
