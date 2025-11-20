package com.example.proyectouces

import android.R
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, "productos.db", null, 4) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE productos (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nombre TEXT NOT NULL)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS productos")
        onCreate(db)
    }

    fun insertarProducto(nombre: String) {
        val db = writableDatabase
        val values = ContentValues()
        values.put("nombre", nombre)
        db.insert("productos", null, values)
        // db.close()
    }

    fun obtenerProductos(): MutableList<Pair<Int,String>> {
        val db = readableDatabase
        val lista = mutableListOf<Pair<Int,String>>()
        val cursor = db.rawQuery("SELECT id, nombre FROM productos", null)
        if (cursor.moveToFirst()) {
            do {
                lista.add(Pair(cursor.getInt(0), cursor.getString(1)))
            } while (cursor.moveToNext())
        }
        cursor.close()
        // db.close()
        return lista
    }

    fun actualizarProducto(id: Int, nuevoNombre: String){
        val db = writableDatabase
        val values = ContentValues()
        values.put("nombre", nuevoNombre)
        db.update("productos", values, "id=?", arrayOf(id.toString()))
    }

    fun eliminarProducto(id:Int){
        val db = writableDatabase
        db.delete("productos", "id=?", arrayOf(id.toString()))
    }
}