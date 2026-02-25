package com.example.practicanavegacion.views

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Column

@Composable
fun PantallaA(navController: NavController) {
    val nombres = listOf("Sergio", "Xochitl", "Mariana")

    Column {
        Text("Lista de Nombres")
        nombres.forEach { nombre ->
            Button(onClick = {
                // Navega a la ruta enviando el nombre [cite: 128, 141]
                navController.navigate("pantallaB/$nombre")
            }) {
                Text(nombre)
            }
        }
    }
}
