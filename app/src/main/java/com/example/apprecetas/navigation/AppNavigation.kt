package com.example.apprecetas.navigation

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.apprecetas.screens.*
import com.example.apprecetas.viewmodel.RecetasViewModel

@Composable
fun AppNavigation(
    viewModel: RecetasViewModel
) {

    val navController = rememberNavController()

    val recetaSeleccionada by
    viewModel.recetaSeleccionada.collectAsState()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {

            HomeScreen(
                recetas = viewModel.obtenerRecetas(),
                onRecetaClick = { id ->

                    viewModel.seleccionarReceta(id)

                    navController.navigate(
                        "detail/$id"
                    )
                }
            )
        }

        composable(
            route = "detail/{id}"
        ) {

            DetailScreen(
                receta = recetaSeleccionada
            )
        }
    }
}