package com.example.mylogin5a

import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mylogin5a.databinding.ActivityMainRegistrarBinding

class MainActivityRegistrar : AppCompatActivity() {

    private lateinit var bindingRegis: ActivityMainRegistrarBinding
    // Instancia de tu manejador de BD
    private lateinit var adminDb: AdminSQLiteOpenHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindingRegis = ActivityMainRegistrarBinding.inflate(layoutInflater)
        setContentView(bindingRegis.root)

        // Inicializar el manejador de la base de datos
        adminDb = AdminSQLiteOpenHelper(this)

        // Para regresar a la principal
        val intentPrinci = Intent(this, MainActivity::class.java)

        bindingRegis.btnCancelar.setOnClickListener {
            startActivity(intentPrinci)
            finish() // Cierra esta actividad para no dejarla en el stack
        }

        // *** Lógica para registrar el usuario ***
        bindingRegis.btnRegistrar.setOnClickListener {
            // 1. Obtener los valores de los EditText
            val usuario = bindingRegis.txtNewUsuario.text.toString().trim()
            val password = bindingRegis.txtNewPassword.text.toString().trim()
            val correo = bindingRegis.txtCorreo.text.toString().trim()
            val nombre = bindingRegis.txtNombre.text.toString().trim()

            // 2. Validar que no estén vacíos (mínimo usuario y password)
            if (usuario.isEmpty() || password.isEmpty() || correo.isEmpty() || nombre.isEmpty()) {
                Toast.makeText(this, "Por favor, completa todos los campos.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 3. Abrir la base de datos en modo escritura
            val db = adminDb.writableDatabase
            val registro = ContentValues()

            // 4. Llenar el objeto ContentValues
            registro.put(AdminSQLiteOpenHelper.COL_USUARIO, usuario)
            registro.put(AdminSQLiteOpenHelper.COL_PASSWORD, password)
            registro.put(AdminSQLiteOpenHelper.COL_CORREO, correo)
            registro.put(AdminSQLiteOpenHelper.COL_NOMBRE, nombre)

            // 5. Insertar el registro en la tabla
            val resultado = db.insert(AdminSQLiteOpenHelper.TABLE_USUARIOS, null, registro)

            // 6. Cerrar la conexión y mostrar mensaje
            db.close()

            if (resultado != -1L) {
                Toast.makeText(this, "Usuario registrado exitosamente.", Toast.LENGTH_SHORT).show()
                // Limpiar campos después del registro
                bindingRegis.txtNewUsuario.setText("")
                bindingRegis.txtNewPassword.setText("")
                bindingRegis.txtCorreo.setText("")
                bindingRegis.txtNombre.setText("")
                // Opcionalmente, llevar al usuario a la pantalla de Login
                startActivity(intentPrinci)
                finish()
            } else {
                // El error -1L puede ser por violación de UNIQUE (si el usuario ya existe)
                Toast.makeText(this, "ERROR: No se pudo registrar. El usuario podría ya existir.", Toast.LENGTH_LONG).show()
            }
        }
    }
}