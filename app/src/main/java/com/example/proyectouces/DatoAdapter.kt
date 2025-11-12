package com.example.proyectouces

import android.app.AlertDialog
import android.widget.EditText
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DatoAdapter(private val datos: MutableList<String>) :
    RecyclerView.Adapter<DatoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvItem: TextView = view.findViewById(R.id.tvItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dato, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.tvItem.text = datos[position]

        // Editar producto con clic corto
        holder.itemView.setOnClickListener {
            val contexto = holder.itemView.context
            val input = EditText(contexto)
            input.setText(datos[position])

            AlertDialog.Builder(contexto)
                .setTitle("Editar producto")
                .setView(input)
                .setPositiveButton("Guardar") { _, _ ->
                    datos[position] = input.text.toString()
                    notifyItemChanged(position)
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }

        // Eliminar producto con clic largo
        holder.itemView.setOnLongClickListener {
            val contexto = holder.itemView.context
            AlertDialog.Builder(contexto)
                .setTitle("Eliminar producto")
                .setMessage("¿Desea eliminar '${datos[position]}'?")
                .setPositiveButton("Eliminar") { _, _ ->
                    datos.removeAt(position)
                    notifyItemRemoved(position)
                }
                .setNegativeButton("Cancelar", null)
                .show()
            true
        }
    }

    override fun getItemCount() = datos.size
}