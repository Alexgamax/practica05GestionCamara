package com.example.practica05gestioncamara.main.activities

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.practica05gestioncamara.R
import com.example.practica05gestioncamara.main.data.ProductRepository
import com.example.practica05gestioncamara.main.models.Product

class ProductDetailActivity : AppCompatActivity() {
    private lateinit var imgDetalle: ImageView
    private lateinit var tvNombre: TextView
    private lateinit var tvCodigo: TextView
    private lateinit var tvPrecio: TextView
    private lateinit var tvCategoria: TextView
    private lateinit var tvDescripcion: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        val codigo = intent.getStringExtra("codigo")

        val product = ProductRepository.getAll().find { it.codigo == codigo }

        imgDetalle = findViewById(R.id.imgDetalle)
        tvNombre = findViewById(R.id.tvNombreDetalle)
        tvCodigo = findViewById(R.id.tvCodigoDetalle)
        tvPrecio = findViewById(R.id.tvPrecioDetalle)
        tvCategoria = findViewById(R.id.tvCategoriaDetalle)
        tvDescripcion = findViewById(R.id.tvDescripcionDetalle)


        product?.let { it ->
            tvNombre.text = it.nombre
            tvCodigo.text = "Código: ${it.codigo}"
            tvPrecio.text = "Precio: $${it.precio}"
            tvCategoria.text = "Categoría: ${it.categoria}"
            tvDescripcion.text = it.descripcion
            it.imagen?.let { imgDetalle.setImageBitmap(it) }
        }
    }
}