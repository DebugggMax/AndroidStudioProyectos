package com.android.guia233.model

data class UsuarioUiState (
    val nombre: String = "",
    val correo: String = "",
    val clave: String = "",
    val direccion: String = "",
    val aceptaTerminos: Boolean = false,
    val errores:  UsuarioErrores = UsuarioErrores()


)