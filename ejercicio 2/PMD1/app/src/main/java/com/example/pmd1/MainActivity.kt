package com.example.pmd1

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pmd1.ui.theme.PMD1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PMD1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ventanaHola(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ventanaHola(modifier: Modifier = Modifier) {

    var pruebaField by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }



    Column(// que caracterisiticas van a cumplir mis columnas
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally, // centra horizontalmente
        verticalArrangement = Arrangement.Top // empieza desde arriba
    ) {  // Codigo ve ventana que se encuentra dentro de las columnas
        OutlinedTextField  (
            value = pruebaField,
            onValueChange = { newText -> pruebaField = newText },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Text(text = "Mete el numero y dale al boton")
        Text(text = "Comprobamos si el numero es primo o no")

        Button(onClick ={
            val num = pruebaField.toIntOrNull()
            if (num == null){
                error = "Este numero no vale"
                resultado = ""
            }else{
                error = ""
                resultado = if(esPrimo(num)){
                    "$num es primo"
                }else {
                    "$num no es primo "
                }
            }
        }) {
            Text("Comprabar")
        }
        if(error.isNotEmpty()){
            Text(text = error, color = Color.Red)
        }
        if(resultado.isNotEmpty()){
            Text(text = resultado)
        }
    }
}

@SuppressLint("SuspiciousIndentation")
fun esPrimo(n: Int): Boolean{
if (n < 2)
return false
for (i in 2 until n){
    if(n % i == 0)
        return false
}
    return true
}