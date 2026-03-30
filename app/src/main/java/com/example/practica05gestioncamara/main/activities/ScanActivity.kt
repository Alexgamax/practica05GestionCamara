package com.example.practica05gestioncamara.main.activities

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practica05gestioncamara.R
import com.example.practica05gestioncamara.main.data.ProductRepository
import com.example.practica05gestioncamara.main.models.Product
import com.google.zxing.integration.android.IntentIntegrator

class ScanActivity : AppCompatActivity() {
    private lateinit var btnEscanear : Button
    private lateinit var etCodigo : EditText
    private lateinit var etNombre: EditText
    private lateinit var etDescripcion : EditText
    private lateinit var etPrecio : EditText
    private lateinit var etCategoria : EditText
    private lateinit var btnGuardar : Button
    private lateinit var imageFoto: ImageView
    private var fotoBitmap: Bitmap? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_scan)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime())
            v.setPadding(0, 0, 0, imeInsets.bottom)
            insets
        }

        etCodigo = findViewById(R.id.etCodigo)
        etNombre = findViewById(R.id.etNombre)
        etDescripcion = findViewById(R.id.etDescripcion)
        etPrecio = findViewById(R.id.etPrecio)
        etCategoria = findViewById(R.id.etCategoria)
        btnEscanear = findViewById(R.id.btnEscanear)
        btnGuardar = findViewById(R.id.btnGuardar)
        imageFoto = findViewById(R.id.imageFoto)

        imageFoto.setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)

            responseLauncher.launch(intent)
        }

        btnEscanear.setOnClickListener { escanearCodigo() }
        btnGuardar.setOnClickListener {

            val codigo = etCodigo.text.toString()
            val nombre = etNombre.text.toString()
            val descripcion = etDescripcion.text.toString()
            val precio = etPrecio.text.toString().toDoubleOrNull() ?: 0.0
            val categoria = etCategoria.text.toString()


            if (codigo.isEmpty() || nombre.isEmpty() || descripcion.isEmpty() || categoria.isEmpty()) {
                Toast.makeText(this, "Campos obligatorios", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (fotoBitmap == null) {
                Toast.makeText(this, "Debes tomar una foto", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val product = Product(
                codigo,
                nombre,
                descripcion,
                precio,
                categoria,
                fotoBitmap
            )

            val success = ProductRepository.addProduct(product)


            if (success) {
                Toast.makeText(this, "Producto guardado", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Arreglo lleno", Toast.LENGTH_SHORT).show()
            }

            limpiar()
        }
    }

    private fun escanearCodigo() {
        val intentIntegrator = IntentIntegrator(this@ScanActivity)
        intentIntegrator.setDesiredBarcodeFormats(IntentIntegrator.ALL_CODE_TYPES)
        intentIntegrator.setPrompt("Lector de codigo")
        intentIntegrator.setCameraId(0)
        intentIntegrator.setBeepEnabled(true)
        intentIntegrator.setBarcodeImageEnabled(true)
        intentIntegrator.setOrientationLocked(true)
        intentIntegrator.initiateScan()
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        val intentResult = IntentIntegrator.parseActivityResult(requestCode, resultCode, data)
        if (intentResult != null) {
            if (intentResult.contents == null) {
                Toast.makeText(this, "Lectura cancelada", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Codigo leido", Toast.LENGTH_SHORT).show()
                etCodigo.setText(intentResult.contents)
                etCodigo.isEnabled = false
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data)
        }
    }

    private fun limpiar() {
        etCodigo.setText("")
        etNombre.setText("")
        etDescripcion.setText("")
        etPrecio.setText("")
        etCategoria.setText("")
        imageFoto.setImageResource(android.R.color.transparent)
        fotoBitmap = null
        etCodigo.requestFocus()
    }

    private val responseLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { activityResult ->
        if (activityResult.resultCode == RESULT_OK) {
            Toast.makeText(this, "Fotografia tomada!!!", Toast.LENGTH_SHORT).show()
            val extras = activityResult.data!!.extras
            val imgBitmap = extras!!["data"] as Bitmap?
            fotoBitmap = imgBitmap
            imageFoto.setImageBitmap(imgBitmap)
        } else {
            Toast.makeText(this, "Proceso cancelado", Toast.LENGTH_SHORT).show()
        }

    }
}