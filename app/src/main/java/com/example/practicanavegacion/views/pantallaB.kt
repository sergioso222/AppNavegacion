package com.example.practicanavegacion.views

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun PantallaB(navController: NavController, nombre: String?) {
    Column {
        Text("Pantalla Detalles: $nombre")
        Button(onClick = {
            navController.navigate("pantallaC")
        }) {
            Text("Ir a Pantalla C")
        }
    }
}