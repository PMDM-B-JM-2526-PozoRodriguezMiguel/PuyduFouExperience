package com.example.puydufouexperience.ui.favoritos

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.puydufouexperience.R
import com.example.puydufouexperience.data.model.Espectaculo
import com.example.puydufouexperience.data.model.EspectaculoFakeData
import com.example.puydufouexperience.data.repository.FavoritosManager
import com.example.puydufouexperience.databinding.FragmentFavoritosBinding
import com.example.puydufouexperience.ui.espectaculos.EspectaculosAdapter

class FavoritosFragment : Fragment(R.layout.fragment_favoritos) {

    private var _binding: FragmentFavoritosBinding? = null
    private val binding get() = _binding!!

    private lateinit var favoritosManager: FavoritosManager

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentFavoritosBinding.bind(view)

        favoritosManager = FavoritosManager(requireContext())

        binding.recyclerFavoritos.layoutManager = LinearLayoutManager(requireContext())
    }

    override fun onResume() {
        super.onResume()
        cargarFavoritos()
    }

    private fun cargarFavoritos() {
        val idsFavoritos = favoritosManager.obtenerFavoritosIds()

        val espectaculosFavoritos: List<Espectaculo> =
            EspectaculoFakeData.lista.filter { idsFavoritos.contains(it.id) }

        val adapter = EspectaculosAdapter(espectaculosFavoritos) { espectaculo ->
            val bundle = Bundle().apply {
                putInt("idEspectaculo", espectaculo.id)
            }
            findNavController().navigate(R.id.detalleFragment, bundle)
        }

        binding.recyclerFavoritos.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
