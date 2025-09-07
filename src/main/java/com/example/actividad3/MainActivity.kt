package com.example.actividad3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.actividad3.interfaz.PantallaFormulario
import com.example.actividad3.interfaz.PantallaListas
import com.example.actividad3.viewmodel.EventoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val eventoViewModel = remember { EventoViewModel() }
            var pantallaActual by remember { mutableStateOf("lista") }

            when (pantallaActual) {
                "lista" -> PantallaListas(
                    viewModel = eventoViewModel,
                    irAFormulario = { pantallaActual = "formulario" }
                )
                "formulario" -> PantallaFormulario(
                    viewModel = eventoViewModel,
                    volverALista = { pantallaActual = "lista" }
                )
            }
        }
    }
}