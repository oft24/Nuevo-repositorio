package com.example.actividad3.interfaz

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.actividad3.model.Evento
import com.example.actividad3.viewmodel.EventoViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaFormulario(
    viewModel: EventoViewModel,
    volverALista: () -> Unit
) {
    var titulo by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var prioridad by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }


    var tituloError by remember { mutableStateOf<String?>(null) }
    var fechaError by remember { mutableStateOf<String?>(null) }
    var prioridadError by remember { mutableStateOf<String?>(null) }
    var descripcionError by remember { mutableStateOf<String?>(null) }
    var errorGeneral by remember { mutableStateOf("") }


    LaunchedEffect(titulo) {
        tituloError = if (titulo.isBlank()) "El título es obligatorio." else null
    }
    LaunchedEffect(fecha) {
        fechaError = if (fecha.isBlank()) "La fecha es obligatoria." else null
    }
    LaunchedEffect(prioridad) {
        prioridadError = if (prioridad.isBlank()) "La prioridad es obligatoria." else null
    }
    LaunchedEffect(descripcion) {
        descripcionError = if (descripcion.isBlank()) "La descripción es obligatoria." else null
    }

    val showDatePicker = remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = System.currentTimeMillis()
    )

    if (showDatePicker.value) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker.value = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        val millis = datePickerState.selectedDateMillis
                        if (millis != null) {
                            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                            fecha = sdf.format(Date(millis))
                        }
                        showDatePicker.value = false
                    }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker.value = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Scaffold { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFA9A9A9))
                    .padding(vertical = 18.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Agregar Evento", color = Color(0xFF000000))
            }

            Column(
                Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = tituloError != null
                )
                tituloError?.let {
                    Text(it, color = Color.Red, style = MaterialTheme.typography.bodySmall)
                }

                OutlinedTextField(
                    value = fecha,
                    onValueChange = { /* sin edición manual */ },
                    readOnly = true,
                    label = { Text("Fecha") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                        .clickable { showDatePicker.value = true },
                    isError = fechaError != null
                )
                fechaError?.let {
                    Text(it, color = Color.Red, style = MaterialTheme.typography.bodySmall)
                }
                Button(
                    onClick = { showDatePicker.value = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Text("Seleccionar fecha")
                }

                OutlinedTextField(
                    value = prioridad,
                    onValueChange = { prioridad = it },
                    label = { Text("Prioridad") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    isError = prioridadError != null
                )
                prioridadError?.let {
                    Text(it, color = Color.Red, style = MaterialTheme.typography.bodySmall)
                }

                OutlinedTextField(
                    value = descripcion,
                    onValueChange = { descripcion = it },
                    label = { Text("Descripción") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    isError = descripcionError != null
                )
                descripcionError?.let {
                    Text(it, color = Color.Red, style = MaterialTheme.typography.bodySmall)
                }

                if (errorGeneral.isNotEmpty()) {
                    Text(errorGeneral, color = Color.Red, modifier = Modifier.padding(top = 8.dp))
                }

                Button(
                    onClick = {
                        val errores = mutableListOf<String>()
                        if (titulo.isBlank()) errores.add(tituloError ?: "El título es obligatorio.")
                        if (fecha.isBlank()) errores.add(fechaError ?: "La fecha es obligatoria.")
                        if (errores.isNotEmpty()) {
                            errorGeneral = "Revisa los campos obligatorios."
                        } else {
                            errorGeneral = ""
                            viewModel.agregarEvento(
                                Evento(titulo, fecha, prioridad, descripcion)
                            )
                            volverALista()
                        }
                    },
                    modifier = Modifier
                            .fillMaxWidth()
                        .padding(top = 16.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                ) {
                    Text("Agregar")
                }
            }
        }
    }
}