package com.example.apprecetas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.apprecetas.navigation.AppNavigation
import com.example.apprecetas.viewmodel.RecetasViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContent {

            val vm: RecetasViewModel = viewModel()

            AppNavigation(vm)
        }
    }
}