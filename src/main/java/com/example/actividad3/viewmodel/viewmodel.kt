package com.example.actividad3.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.actividad3.model.Evento

class EventoViewModel {
    val eventos = mutableStateListOf<Evento>()

    var eventoAgregado by mutableStateOf(false)

    fun agregarEvento(evento: Evento) {
        eventos.add(0, evento)
        eventoAgregado = true
    }

    fun eliminarEvento(index: Int) {
        if (index in 0 until eventos.size) {
            eventos.removeAt(index)
        }
    }
}