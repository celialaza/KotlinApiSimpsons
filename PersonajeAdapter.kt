package com.example.ud13p2

import Personaje
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ud13p2.databinding.ItemPersonajeBinding
import com.squareup.picasso.Picasso

class PersonajeAdapter(private val onClick: (Personaje) -> Unit) :
    RecyclerView.Adapter<PersonajeAdapter.ViewHolder>() {

    private var lista = listOf<Personaje>()

    fun updateList(newList: List<Personaje>) {
        lista = newList
        notifyDataSetChanged()
    }

    inner class ViewHolder(val binding: ItemPersonajeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemPersonajeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val p = lista[position]

        holder.binding.tvNombre.text = p.nombre
        Picasso.get()
            .load(p.urlImagen)
            .placeholder(android.R.drawable.ic_menu_report_image) // Icono mientras carga
            .error(android.R.drawable.ic_menu_close_clear_cancel) // Icono si falla
            .into(holder.binding.ivPersonaje, object : com.squareup.picasso.Callback {
                override fun onSuccess() {
                }
                override fun onError(e: Exception?) {
                    Log.e("PICASSO_ERROR", "Error cargando: ${e?.message}")
                }
            })

        holder.binding.root.setOnClickListener {
            onClick(p)
        }
    }

    override fun getItemCount() = lista.size
}