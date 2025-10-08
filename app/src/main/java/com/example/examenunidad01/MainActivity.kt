package com.example.examenunidad01

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var txtUser : EditText
    private lateinit var txtPass : EditText
    private lateinit var btnIngresa : Button
    private lateinit var btnCerrar : Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        iniciarComponentes()
        eventosClic()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun iniciarComponentes(){
        txtUser= findViewById(R.id.txtUser)
        txtPass = findViewById(R.id.txtPass)
        btnIngresa = findViewById(R.id.btnIngresa)
        btnCerrar = findViewById(R.id.btnCerrar)
    }

    fun eventosClic(){
        btnIngresa.setOnClickListener {
            val usuario = txtUser.text.toString()
            val pass = txtPass.text.toString()

            if (usuario.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, getString(R.string.strFalta), Toast.LENGTH_SHORT).show()
            } else {
                val userOk = getString(R.string.user)
                val passOk = getString(R.string.paa)

                if (usuario == userOk && pass == passOk) {
                    val intent = Intent(this, RectanguloActivity::class.java)
                    intent.putExtra("nombre", getString(R.string.nombre))
                    startActivity(intent)
                } else {
                    Toast.makeText(this, getString(R.string.strIncorrecto), Toast.LENGTH_SHORT).show()
                }
            }
        }

        btnCerrar.setOnClickListener({
            val builder = AlertDialog.Builder(this)
            builder.setTitle("App Examen")
            builder.setMessage("Deseas salir de la aplicacion?")

            builder.setPositiveButton("Aceptar"){ dialog, which ->
                finish()
            }

            builder.setNegativeButton("Cancelar") { dialog, which ->
                Toast.makeText(applicationContext,
                    "Cancelar", Toast.LENGTH_SHORT).show()
            }

            builder.setNeutralButton("Quiza") { dialog, which ->
                Toast.makeText(applicationContext,
                    "Quiza", Toast.LENGTH_SHORT).show()
            }
            builder.show()
        })
    }

}