package com.example.puydufouexperience.ui.detalle

import android.app.NotificationManager
import android.content.Context
import android.os.Bundle
import android.view.View
import androidx.core.app.NotificationCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.puydufouexperience.R
import com.example.puydufouexperience.data.repository.FavoritosManager
import com.example.puydufouexperience.databinding.FragmentDetalleBinding

class DetalleFragment : Fragment(R.layout.fragment_detalle) {

    private var _binding: FragmentDetalleBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetalleViewModel by viewModels()
    private lateinit var favoritosManager: FavoritosManager

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentDetalleBinding.bind(view)

        favoritosManager = FavoritosManager(requireContext())

        val id = arguments?.getInt("idEspectaculo") ?: return
        val espectaculo = viewModel.obtenerEspectaculo(id) ?: return

        binding.imgDetalle.setImageResource(espectaculo.imagenResId)
        binding.tvNombre.text = espectaculo.nombre
        binding.tvDescripcion.text = espectaculo.descripcion
        binding.tvHorario.text = espectaculo.horario
        binding.tvDuracion.text = espectaculo.duracion
        binding.tvZona.text = espectaculo.zona

        actualizarBotonFavorito(id)

        binding.btnFavorito.setOnClickListener {
            favoritosManager.toggleFavorito(id)
            actualizarBotonFavorito(id)
        }

        binding.btnNotificacion.setOnClickListener {
            if (notificacionesActivadas()) {
                crearNotificacion(espectaculo.nombre)
            }
        }
    }

    private fun actualizarBotonFavorito(id: Int) {
        binding.btnFavorito.text =
            if (favoritosManager.esFavorito(id)) {
                getString(R.string.btn_favorito_remove)
            } else {
                getString(R.string.btn_favorito_add)
            }
    }

    private fun notificacionesActivadas(): Boolean {
        val prefs = requireContext()
            .getSharedPreferences("ajustes_prefs", Context.MODE_PRIVATE)
        return prefs.getBoolean("notificaciones_activadas", true)
    }

    private fun crearNotificacion(nombreEspectaculo: String) {
        val notification = NotificationCompat.Builder(
            requireContext(),
            "recordatorios"
        )
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Recordatorio")
            .setContentText("No olvides el espectáculo: $nombreEspectaculo")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        val manager =
            requireContext().getSystemService(NotificationManager::class.java)

        manager.notify(nombreEspectaculo.hashCode(), notification)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
