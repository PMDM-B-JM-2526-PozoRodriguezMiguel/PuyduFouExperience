package com.example.puydufouexperience.ui.espectaculos

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.puydufouexperience.R
import com.example.puydufouexperience.databinding.FragmentEspectaculosBinding

class EspectaculosFragment : Fragment(R.layout.fragment_espectaculos) {

    private var _binding: FragmentEspectaculosBinding? = null
    private val binding get() = _binding!!

    private val viewModel: EspectaculosViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentEspectaculosBinding.bind(view)

        val adapter = EspectaculosAdapter(viewModel.obtenerEspectaculos()) { espectaculo ->
            val bundle = Bundle().apply {
                putInt("idEspectaculo", espectaculo.id)
            }

            findNavController().navigate(
                R.id.action_espectaculosFragment_to_detalleFragment,
                bundle
            )
        }

        binding.recyclerEspectaculos.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerEspectaculos.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
