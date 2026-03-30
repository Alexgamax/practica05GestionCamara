package com.example.practica05gestioncamara.main.data

import com.example.practica05gestioncamara.main.models.Product

object ProductRepository {
    val productos = arrayOfNulls<Product>(10)
    var index = 0

    fun addProduct(product: Product): Boolean {
        return if (index < 10) {
            productos[index] = product
            index++
            true
        } else {
            false
        }
    }

    fun getAll(): List<Product> {
        return productos.filterNotNull()
    }

    fun buscarPorCodigo(codigo: String): Product? {
        return productos.filterNotNull().find { it.codigo == codigo }
    }
}