package com.example.puydufouexperience.ui.espectaculos

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.puydufouexperience.data.model.Espectaculo
import com.example.puydufouexperience.databinding.ItemEspectaculoBinding

class EspectaculosAdapter(
    private val lista: List<Espectaculo>,
    private val onClick: (Espectaculo) -> Unit
) : RecyclerView.Adapter<EspectaculosAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemEspectaculoBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEspectaculoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val espectaculo = lista[position]

        holder.binding.imgEspectaculo.setImageResource(espectaculo.imagenResId)
        holder.binding.tvNombre.text = espectaculo.nombre
        holder.binding.tvHorario.text = espectaculo.horario
        holder.binding.tvZona.text = espectaculo.zona

        holder.binding.root.setOnClickListener {
            onClick(espectaculo)
        }
    }

    override fun getItemCount(): Int = lista.size
}
