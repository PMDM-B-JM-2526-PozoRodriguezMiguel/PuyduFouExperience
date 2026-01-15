package com.example.puydufouexperience.ui.ajustes

import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.example.puydufouexperience.R
import com.example.puydufouexperience.databinding.FragmentAjustesBinding

class AjustesFragment : Fragment(R.layout.fragment_ajustes) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentAjustesBinding.bind(view)

        val prefs = requireContext()
            .getSharedPreferences("ajustes_prefs", Context.MODE_PRIVATE)

        // ESTADOS GUARDADOS
        binding.switchTema.isChecked = prefs.getBoolean("tema_oscuro", false)
        binding.switchNotificaciones.isChecked =
            prefs.getBoolean("notificaciones_activadas", true)

        binding.switchTema.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("tema_oscuro", isChecked).apply()

            AppCompatDelegate.setDefaultNightMode(
                if (isChecked)
                    AppCompatDelegate.MODE_NIGHT_YES
                else
                    AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        binding.switchNotificaciones.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit()
                .putBoolean("notificaciones_activadas", isChecked)
                .apply()
        }
    }
}
