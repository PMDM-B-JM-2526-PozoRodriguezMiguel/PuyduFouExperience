package com.example.puydufouexperience.data.repository

import com.example.puydufouexperience.data.model.Espectaculo
import com.example.puydufouexperience.data.model.EspectaculoFakeData

class EspectaculoRepository {

    fun obtenerEspectaculos(): List<Espectaculo> {
        return EspectaculoFakeData.lista
    }

    fun obtenerPorId(id: Int): Espectaculo? {
        return EspectaculoFakeData.lista.find { it.id == id }
    }
}
