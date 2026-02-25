package com.example.practicanavegacion.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practicanavegacion.views.PantallaA
import com.example.practicanavegacion.views.PantallaB
import com.example.practicanavegacion.views.PantallaC

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "pantallaA"
    ) {
        composable(route = "pantallaA") { PantallaA(navController) }

        // Ruta con argumento para el nombre [cite: 125]
        composable(route = "pantallaB/{nombre}") { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre")
            PantallaB(navController, nombre)
        }

        composable(route = "pantallaC") { PantallaC(navController) }
    }
}