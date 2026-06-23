package com.example.apprecetas.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.apprecetas.model.Receta

@Composable
fun HomeScreen(
    recetas: List<Receta>,
    onRecetaClick: (Int) -> Unit
) {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {

        items(recetas) { receta ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .clickable {
                        onRecetaClick(receta.id)
                    }
            ) {

                Text(
                    text = receta.nombre,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}