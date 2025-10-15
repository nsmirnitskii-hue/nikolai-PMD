package com.example.calcular_promedio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.calcular_promedio.ui.theme.Calcular_PromedioTheme
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Calcular_PromedioTheme {
                AppNavigation()
                }
            }
        }
    }

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var numeros = remember { mutableStateListOf<Int>() }

    NavHost(navController = navController, startDestination = "main") {
        composable("main") {
            MainScreen(navController, numeros)
        }
        composable("result") {
            ResultScreen(navController, numeros)
        }
    }
}

@Composable
fun MainScreen(navController: NavController, numeros: MutableList<Int>) {
    var numero by remember { mutableStateOf("") }
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Introduce un número")
        OutlinedTextField(
            value = numero,
            onValueChange = { nuevoValor ->
                numero = nuevoValor
            },
            label = { Text("Número") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        Spacer(modifier = Modifier.height(15.dp))

        ElevatedButton(onClick = {
            if (numero.isNotBlank()) {
                try {
                    val num = numero.toInt()
                    numeros.add(num)
                    numero = "" // Limpia el campo
                    Toast.makeText(context, "Número añadido", Toast.LENGTH_SHORT).show()
                } catch (e: NumberFormatException) {
                    Toast.makeText(context, "Error: introduce un número válido", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(context, "Por favor, introduce un número", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Añadir número")
        }

        Spacer(modifier = Modifier.height(10.dp))

        ElevatedButton(onClick = {
            if (numeros.isNotEmpty()) {
                navController.navigate("result")
            } else {
                Toast.makeText(context, "No hay números añadidos", Toast.LENGTH_SHORT).show()
            }
        }) {
            Text("Calcular Promedio")
        }
    }
}



