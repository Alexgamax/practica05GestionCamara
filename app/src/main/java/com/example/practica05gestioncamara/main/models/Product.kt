package com.example.practica05gestioncamara.main.models

import android.graphics.Bitmap
import java.io.Serializable

data class Product (
    var codigo: String,
    var nombre: String,
    var descripcion: String,
    var precio: Double,
    var categoria: String,
    var imagen: Bitmap?
) : Serializable