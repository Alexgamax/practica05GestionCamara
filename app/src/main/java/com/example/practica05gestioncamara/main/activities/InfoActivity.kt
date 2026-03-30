package com.example.practica05gestioncamara.main.activities

import android.app.NotificationChannel
import android.app.PendingIntent
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import android.app.NotificationManager
import android.os.Build
import com.example.practica05gestioncamara.R
import com.example.practica05gestioncamara.main.data.ProductRepository
import com.google.android.material.button.MaterialButton
import com.google.zxing.integration.android.IntentIntegrator

class InfoActivity : AppCompatActivity() {
    private lateinit var btnBuscar: MaterialButton
    private lateinit var btnBusquedaEscaner: MaterialButton
    private lateinit var etBuscar: EditText
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_info)

        btnBuscar = findViewById(R.id.btnBuscar)
        btnBusquedaEscaner = findViewById(R.id.btnBusquedaEscaner)
        etBuscar = findViewById(R.id.etBuscar)

        btnBusquedaEscaner.setOnClickListener {
            escanearCodigo()
        }

        btnBuscar.setOnClickListener {
            val codigo = etBuscar.text.toString().trim()

            val producto = ProductRepository.buscarPorCodigo(codigo)

            if (producto == null) Toast.makeText(this, "Producto no encontrado", Toast.LENGTH_SHORT).show()
            else {
                mostrarNotificacion(producto.codigo)
            }
        }
    }

    private fun mostrarNotificacion(codigo: String) {

        val intent = Intent(this, ProductDetailActivity::class.java)
        intent.putExtra("codigo", codigo)

        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(this, "canal_productos")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Producto encontrado: toca para ver detalles")
            .setContentText("¿Deseas ver el producto?")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)

        val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "canal_productos",
                "Productos",
                NotificationManager.IMPORTANCE_HIGH
            )
            notificationManager.createNotificationChannel(channel)
        }

        notificationManager.notify(1, builder.build())
    }

    private fun escanearCodigo() {
        val intentIntegrator = IntentIntegrator(this@InfoActivity)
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
                etBuscar.setText(intentResult.contents)
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data)
        }
    }
}