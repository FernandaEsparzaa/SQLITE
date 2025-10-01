package com.example.mylogin5a // Asegúrate de que este sea tu paquete correcto

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AdminSQLiteOpenHelper(
    context: Context,
    name: String,
    factory: SQLiteDatabase.CursorFactory?,
    version: Int
) : SQLiteOpenHelper(context, name, factory, version) {

    // Nombres de la base de datos y tabla, y columnas
    companion object {
        private const val DATABASE_NAME = "administracion" // Nombre de tu DB
        private const val DATABASE_VERSION = 1
        // Tabla de usuarios
        const val TABLE_USUARIOS = "usuarios"
        const val COL_ID = "id" // Clave primaria
        const val COL_USUARIO = "usuario"
        const val COL_PASSWORD = "password"
        const val COL_CORREO = "correo"
        const val COL_NOMBRE = "nombre"
    }

    // Constructor simplificado
    constructor(context: Context) : this(
        context,
        DATABASE_NAME,
        null,
        DATABASE_VERSION
    )

    // Se llama cuando la base de datos se crea por primera vez
    override fun onCreate(db: SQLiteDatabase?) {
        val crearTabla = "CREATE TABLE $TABLE_USUARIOS (" +
                "$COL_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COL_USUARIO TEXT UNIQUE, " + // Usuario debe ser único
                "$COL_PASSWORD TEXT, " +
                "$COL_CORREO TEXT, " +
                "$COL_NOMBRE TEXT)"
        db?.execSQL(crearTabla)
    }

    // Se llama cuando la base de datos necesita ser actualizada
    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        // Por ahora, solo elimina y recrea la tabla si la versión cambia
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_USUARIOS")
        onCreate(db)
    }
}