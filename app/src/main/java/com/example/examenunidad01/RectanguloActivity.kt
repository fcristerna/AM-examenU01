package com.example.examenunidad01

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apprectangulo.Rectangulo

class RectanguloActivity : AppCompatActivity() {

    private lateinit var txtNombre: TextView
    private lateinit var txtBase : EditText
    private lateinit var txtAltura : EditText
    private lateinit var spnOpciones : Spinner
    private lateinit var txtResultado : TextView
    private lateinit var btnCalcular : Button
    private lateinit var btnLimpiar : Button
    private lateinit var btnRegresar : Button
    private var pos : Int=0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_rectangulo)

        iniciarComponentes()
        eventosClic()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


    fun iniciarComponentes(){
        txtNombre = findViewById(R.id.txtNombre)
        txtResultado = findViewById(R.id.txtResultado)
        txtBase = findViewById(R.id.txtBase)
        txtAltura = findViewById(R.id.txtAltura)
        btnCalcular = findViewById(R.id.btnCalcular)
        btnLimpiar = findViewById(R.id.btnLimpiar)
        btnRegresar = findViewById(R.id.btnCerrar)
        spnOpciones = findViewById(R.id.spnOpciones)


        var nombre: String = intent.getStringExtra("nombre").toString()
        txtNombre.text = "Nombre Usuario: " + nombre

        val items = resources.getStringArray(R.array.operaciones)
        val adapter = ArrayAdapter(this,android.R.layout.simple_list_item_1,items)
        spnOpciones.adapter = adapter
    }

    fun eventosClic(){
        spnOpciones.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                pos=position
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                TODO("Not yet implemented")
            }
        }

        btnCalcular.setOnClickListener(View.OnClickListener{

            if (txtBase.text.toString().contentEquals("") ||
                txtAltura.text.toString().contentEquals("")){
                    Toast.makeText(
                        this,
                        "Falto capturar algun dato",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {
                val rect = Rectangulo()
                rect.base = txtBase.text.toString().toFloat()
                rect.altura = txtAltura.text.toString().toFloat()


                val resultado = when (pos) {
                    0 -> rect.calculoArea()
                    1 -> rect.calculoPerimetro()
                    else -> 0.0f
                }
                txtResultado.setText(getString(R.string.strResultado) + " " + resultado.toString())
            }
        })

        btnLimpiar.setOnClickListener(View.OnClickListener{
            txtAltura.setText("")
            txtBase.setText("")
            spnOpciones.setSelection(0)
            txtResultado.setText(getString(R.string.strResultado))
        })

        btnRegresar.setOnClickListener(View.OnClickListener{
            val builder = AlertDialog.Builder(this)
            builder.setTitle("App Rectangulo")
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