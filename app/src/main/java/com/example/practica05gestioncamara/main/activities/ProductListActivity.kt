package com.example.practica05gestioncamara.main.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.practica05gestioncamara.R
import com.example.practica05gestioncamara.main.adapters.ProductAdapter
import com.example.practica05gestioncamara.main.data.ProductRepository

class ProductListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_list)

        val recycler = findViewById<RecyclerView>(R.id.recyclerProductos)

        val lista = ProductRepository.getAll()

        val adapter = ProductAdapter(lista) { producto ->

            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("codigo", producto.codigo)
            startActivity(intent)
        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter
    }
}