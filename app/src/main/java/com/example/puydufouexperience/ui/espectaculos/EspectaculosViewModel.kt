package com.example.puydufouexperience.ui.espectaculos

import androidx.lifecycle.ViewModel
import com.example.puydufouexperience.data.model.Espectaculo
import com.example.puydufouexperience.data.repository.EspectaculoRepository

class EspectaculosViewModel : ViewModel() {

    private val repository = EspectaculoRepository()

    fun obtenerEspectaculos(): List<Espectaculo> {
        return repository.obtenerEspectaculos()
    }
}
