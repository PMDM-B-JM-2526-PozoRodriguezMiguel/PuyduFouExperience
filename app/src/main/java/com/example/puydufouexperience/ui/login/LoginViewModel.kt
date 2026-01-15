package com.example.puydufouexperience.ui.login

import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    fun loginCorrecto(usuario: String, password: String): Boolean {
        return usuario == "demo" && password == "demo"
    }
}
