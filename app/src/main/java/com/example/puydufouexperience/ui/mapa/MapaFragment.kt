package com.example.puydufouexperience.ui.mapa

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.puydufouexperience.R
import com.example.puydufouexperience.data.repository.EspectaculoRepository
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapaFragment : Fragment(R.layout.fragment_mapa), OnMapReadyCallback {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mapFragment = childFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment

        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(map: GoogleMap) {
        val centro = LatLng(39.857, -4.025)
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(centro, 16f))

        val repository = EspectaculoRepository()

        repository.obtenerEspectaculos().forEach { espectaculo ->
            val marker = map.addMarker(
                MarkerOptions()
                    .position(LatLng(espectaculo.latitud, espectaculo.longitud))
                    .title(espectaculo.nombre)
            )

            marker?.tag = espectaculo.id
        }

        map.setOnMarkerClickListener { marker ->
            val idEspectaculo = marker.tag as? Int ?: return@setOnMarkerClickListener false

            val bundle = Bundle().apply {
                putInt("idEspectaculo", idEspectaculo)
            }

            findNavController().navigate(
                R.id.detalleFragment,
                bundle
            )

            true
        }
    }
}
