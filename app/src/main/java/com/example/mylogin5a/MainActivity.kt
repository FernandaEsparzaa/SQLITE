package com.example.mylogin5a

import android.content.Intent
import android.database.Cursor
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mylogin5a.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    // Debes tener esta clase creada para usar la base de datos
    private lateinit var adminDb: AdminSQLiteOpenHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar el manejador de la base de datos
        adminDb = AdminSQLiteOpenHelper(this)

        // 1. Cuando hacemos click en registrarse
        binding.tvRegistrarse.setOnClickListener {
            val intentRegistrar = Intent(this, MainActivityRegistrar::class.java)
            startActivity(intentRegistrar)
        }

        // 2. Lógica para iniciar sesión
        binding.btnLogin.setOnClickListener {
            // CRÍTICO: Usar binding. para acceder a las vistas
            val usuario = binding.txtUsuario.text.toString().trim()
            val password = binding.txtPassword.text.toString().trim()

            // Validar campos
            if (usuario.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Introduce usuario y contraseña.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Abrir la base de datos en modo lectura
            val db = adminDb.readableDatabase

            // Definir la consulta SELECT
            val columnas = arrayOf(AdminSQLiteOpenHelper.COL_ID)
            val seleccion = "${AdminSQLiteOpenHelper.COL_USUARIO} = ? AND ${AdminSQLiteOpenHelper.COL_PASSWORD} = ?"
            val argumentosSeleccion = arrayOf(usuario, password)

            val cursor: Cursor? = db.query(
                AdminSQLiteOpenHelper.TABLE_USUARIOS,
                columnas,
                seleccion,
                argumentosSeleccion,
                null, null, null
            )

            // Verificar si se encontró el usuario
            if (cursor != null && cursor.moveToFirst()) {
                // Inicio de sesión exitoso
                Toast.makeText(this, "¡Bienvenido/a $usuario! Login OK.", Toast.LENGTH_LONG).show()

                // Opción 1 (Elegida): Simplemente limpiar los campos después del éxito.
                binding.txtUsuario.setText("")
                binding.txtPassword.setText("")

                // Opción 2: Si quieres que el usuario permanezca logeado,
                // NO borres los campos, pero tu app se queda aquí.

                // NOTA: Eliminamos la navegación a HomeActivity aquí.

            } else {
                // Credenciales incorrectas
                Toast.makeText(this, "Usuario o contraseña incorrectos.", Toast.LENGTH_LONG).show()
            }

            // Cerrar recursos
            cursor?.close()
            db.close()
        }
    }
}