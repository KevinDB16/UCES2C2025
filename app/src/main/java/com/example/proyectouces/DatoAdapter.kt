package com.example.proyectouces

import android.app.AlertDialog
import android.widget.EditText
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DatoAdapter(
    private val datos: MutableList<Pair<Int, String>>,
    private val db: DBHelper
    ):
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
        val (id, nombre) = datos[position]
        holder.tvItem.text = nombre


        holder.itemView.setOnClickListener {
            val contexto = holder.itemView.context
            val input = EditText(contexto)
            input.setText(nombre)

            AlertDialog.Builder(contexto)
                .setTitle("Editar producto")
                .setView(input)
                .setPositiveButton("Guardar") { _, _ ->
                    val nuevoNombre = input.text.toString()
                    db.actualizarProducto(id, nuevoNombre)
                    datos[position] = Pair(id, nuevoNombre)
                    notifyItemChanged(position)
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }


        holder.itemView.setOnLongClickListener {
            val contexto = holder.itemView.context
            AlertDialog.Builder(contexto)
                .setTitle("Eliminar producto")
                .setMessage("¿Desea eliminar '${datos[position]}'?")
                .setPositiveButton("Eliminar") { _, _ ->
                    db.eliminarProducto(id)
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