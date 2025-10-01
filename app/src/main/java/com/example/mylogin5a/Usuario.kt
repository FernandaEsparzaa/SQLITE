package com.example.mylogin5a // Asegúrate de que este sea tu paquete correcto

data class Usuario(
    var id: Int = 0,
    var usuario: String,
    var password: String,
    var correo: String,
    var nombre: String
)