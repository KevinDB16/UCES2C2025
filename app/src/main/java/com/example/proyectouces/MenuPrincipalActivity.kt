package com.example.proyectouces

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
//import com.example.pruebaprimeraclase.R
import com.google.android.material.snackbar.Snackbar

class MenuPrincipalActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_principal)

        val usuario = intent.getStringExtra("usuario") ?: "Usuario"
        val tvSaludo = findViewById<TextView>(R.id.tvSaludo)
        tvSaludo.text = "Bienvenido $usuario"

        Snackbar.make(findViewById(android.R.id.content), "Sesión iniciada correctamente", Snackbar.LENGTH_LONG)
            .show()

        val rvLista = findViewById<RecyclerView>(R.id.rvLista)
        rvLista.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)


        val dbHelper = DBHelper(this)


        val datos = dbHelper.obtenerProductos()


        val adapter = DatoAdapter(datos, dbHelper)
        rvLista.adapter = adapter

        val btnAgregar = findViewById<Button>(R.id.btnAgregar)
        btnAgregar.setOnClickListener {
            val input = EditText(this)
            AlertDialog.Builder(this)
                .setTitle("Nuevo producto")
                .setMessage("Ingrese el nombre del producto:")
                .setView(input)
                .setPositiveButton("Agregar") { _, _ ->
                    val nombre = input.text.toString()
                    if (nombre.isNotEmpty()) {
                        dbHelper.insertarProducto(nombre)
                        val nuevaLista = dbHelper.obtenerProductos()
                        datos.clear()
                        datos.addAll(nuevaLista)
                        adapter.notifyDataSetChanged()
                    }
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }

    override fun onBackPressed() {
        AlertDialog.Builder(this)
            .setTitle("Cerrar sesión")
            .setMessage("¿Desea cerrar la sesión?")
            .setPositiveButton("Sí") { _, _ ->
                finish()
            }
            .setNegativeButton("No", null)
            .show()
    }
}