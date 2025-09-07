package com.example.actividad3.interfaz

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.actividad3.viewmodel.EventoViewModel

@Composable
fun PantallaListas(
    viewModel: EventoViewModel,
    irAFormulario: () -> Unit
) {
    val eventos = viewModel.eventos

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = irAFormulario,
                containerColor = Color(0xFFA9A9A9)
            ) {
                Text("+", color = Color.Black)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("Lista de Eventos", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(12.dp))


            if (eventos.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center

                ) {
                    Text("No hay eventos aún.")
                }
            } else {
                eventos.forEachIndexed { i, evento ->
                    var isAdded by remember { mutableStateOf(false) }
                    val offset by animateDpAsState(
                        targetValue = if (isAdded) 0.dp else 100.dp,
                        label = "evento-aparece"
                    )
                    LaunchedEffect(Unit) { isAdded = true }
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .offset(y = offset),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Row(
                                Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                Column(Modifier.weight(1f)) {
                                    Text(evento.titulo, style = MaterialTheme.typography.bodyLarge)
                                    Text(evento.descripcion, style = MaterialTheme.typography.bodySmall)
                                    Row(Modifier.padding(top = 8.dp)) {
                                        Text("Fecha: ${evento.fecha}", color = Color.Gray)
                                        Spacer(Modifier.width(16.dp))
                                        Text("Prioridad: ${evento.prioridad}", color = Color.Gray)
                                    }
                                }
                                IconButton(
                                    onClick = { viewModel.eliminarEvento(i) }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Eliminar",
                                        tint = Color.Red
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}