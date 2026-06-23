package com.example.apprecetas.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.apprecetas.model.Receta

@Composable
fun DetailScreen(
    receta: Receta?
) {

    receta?.let {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = it.nombre,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(text = it.descripcion)
        }
    }
}