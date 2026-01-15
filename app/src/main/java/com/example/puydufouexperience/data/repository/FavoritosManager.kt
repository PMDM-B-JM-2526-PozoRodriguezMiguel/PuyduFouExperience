package com.example.puydufouexperience.data.repository

import android.content.Context

class FavoritosManager(context: Context) {

    private val prefs =
        context.getSharedPreferences("favoritos_prefs", Context.MODE_PRIVATE)

    fun esFavorito(id: Int): Boolean {
        return prefs.contains(id.toString())
    }

    fun toggleFavorito(id: Int) {
        val key = id.toString()
        val editor = prefs.edit()

        if (prefs.contains(key)) {
            editor.remove(key)
        } else {
            editor.putBoolean(key, true)
        }

        editor.apply()
    }

    fun obtenerFavoritosIds(): Set<Int> {
        return prefs.all.keys.mapNotNull { it.toIntOrNull() }.toSet()
    }

    fun limpiarFavoritos() {
        prefs.edit().clear().apply()
    }
}
