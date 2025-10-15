package com.example.calcular_promedio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ResultScreen(navController: NavController, numeros: MutableList<Int>) {
    val promedio = if (numeros.isNotEmpty()) {
        numeros.sum().toDouble() / numeros.size
    } else 0.0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "El promedio es: %.2f".format(promedio))
        Spacer(modifier = Modifier.height(20.dp))
        ElevatedButton(onClick = {
            numeros.clear() // Reinicia la lista
            navController.navigate("main") {
                popUpTo("main") { inclusive = true }
            }
        }) {
            Text("Reiniciar")
        }
    }
}