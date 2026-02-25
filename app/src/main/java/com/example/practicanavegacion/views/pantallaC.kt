package com.example.practicanavegacion.views

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun PantallaC(navController: NavController) {
    Column {
        Text("Mensaje final: ¡Confirmado!")
        Button(onClick = {
            // Regresa al inicio limpiando el historial [cite: 137, 143]
            navController.navigate("pantallaA") {
                popUpTo("pantallaA") { inclusive = true }
            }
        }) {
            Text("Regresar al inicio")
        }
    }
}