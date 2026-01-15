package com.example.puydufouexperience.ui.detalle

import androidx.lifecycle.ViewModel
import com.example.puydufouexperience.data.model.Espectaculo
import com.example.puydufouexperience.data.repository.EspectaculoRepository

class DetalleViewModel : ViewModel() {

    private val repository = EspectaculoRepository()

    fun obtenerEspectaculo(id: Int): Espectaculo? {
        return repository.obtenerPorId(id)
    }
}
