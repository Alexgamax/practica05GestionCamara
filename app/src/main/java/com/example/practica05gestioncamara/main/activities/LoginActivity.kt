package com.example.practica05gestioncamara.main.activities

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.practica05gestioncamara.R
import com.google.android.material.button.MaterialButton

class LoginActivity : AppCompatActivity() {
    private lateinit var etUser: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnEntrar: MaterialButton
    private lateinit var textAdvice: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etUser = findViewById(R.id.etUser)
        etPassword = findViewById(R.id.etPassword)
        btnEntrar = findViewById(R.id.btnEntrar)
        textAdvice = findViewById(R.id.textAdvice)

        btnEntrar.setOnClickListener { v ->
            val user = etUser.text.toString().trim();
            val password = etPassword.text.toString().trim();
            if (user.equals("admin") && password.equals("1234")){
                textAdvice.text = ""
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
            } else {
                textAdvice.text = "Usuario o contraseña incorrectos"
            }
        }
    }
}