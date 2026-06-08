package com.example.myapplication


import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.RadioButton


class MainActivity : AppCompatActivity() {


    private lateinit var txtNombre: EditText
    private lateinit var txtResultado: TextView


    private lateinit var rbHombre: RadioButton


    private lateinit var rbMujer: RadioButton


    private lateinit var chkAlto: CheckBox
    private lateinit var chkFeo: CheckBox
    private lateinit var chkListo: CheckBox
    private lateinit var chkExtravagante: CheckBox
    private lateinit var chkGuapo: CheckBox
    private lateinit var chkRaro: CheckBox
    private lateinit var chkPersistente: CheckBox
    private lateinit var chkChaparro: CheckBox
    private lateinit var chkIndependiente: CheckBox
    private lateinit var chkJusto: CheckBox
    private lateinit var chkGacho: CheckBox


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        txtNombre = findViewById(R.id.txtNombre)
        txtResultado = findViewById(R.id.txtResultado)


        rbHombre = findViewById(R.id.rbHombre)
        rbMujer = findViewById(R.id.rbMujer)


        chkAlto = findViewById(R.id.chkAlto)
        chkFeo = findViewById(R.id.chkFeo)
        chkListo = findViewById(R.id.chkListo)
        chkExtravagante = findViewById(R.id.chkExtravagante)
        chkGuapo = findViewById(R.id.chkGuapo)
        chkRaro = findViewById(R.id.chkRaro)
        chkPersistente = findViewById(R.id.chkPersistente)
        chkChaparro = findViewById(R.id.chkChaparro)
        chkIndependiente = findViewById(R.id.chkIndependiente)
        chkJusto = findViewById(R.id.chkJusto)
        chkGacho = findViewById(R.id.chkGacho)


        val btnCriticar = findViewById<Button>(R.id.btnCriticar)


        btnCriticar.setOnClickListener {


            val nombre = txtNombre.text.toString()


            val esMujer = rbMujer.isChecked


            val caracteristicas = mutableListOf<String>()


            if (chkAlto.isChecked)
                caracteristicas.add(if (esMujer) "alta" else "alto")


            if (chkFeo.isChecked)
                caracteristicas.add(if (esMujer) "fea" else "feo")


            if (chkListo.isChecked)
                caracteristicas.add(if (esMujer) "lista" else "listo")


            if (chkExtravagante.isChecked)
                caracteristicas.add("extravagante")


            if (chkGuapo.isChecked)
                caracteristicas.add(if (esMujer) "guapa" else "guapo")


            if (chkRaro.isChecked)
                caracteristicas.add(if (esMujer) "rara" else "raro")


            if (chkPersistente.isChecked)
                caracteristicas.add("persistente")


            if (chkChaparro.isChecked)
                caracteristicas.add(if (esMujer) "chaparra" else "chaparro")


            if (chkIndependiente.isChecked)
                caracteristicas.add("independiente")


            if (chkJusto.isChecked)
                caracteristicas.add(if (esMujer) "justa" else "justo")


            if (chkGacho.isChecked)
                caracteristicas.add(if (esMujer) "gacha" else "gacho")


            val descripcion = when (caracteristicas.size) {
                0 -> ""
                1 -> caracteristicas[0]
                2 -> caracteristicas.joinToString(" y ")
                else -> {
                    caracteristicas.dropLast(1).joinToString(", ") +
                            " y " +
                            caracteristicas.last()
                }
            }

            val resultado = if (caracteristicas.isNotEmpty()) {
                "$nombre es $descripcion."
            } else {
                "$nombre no tiene características seleccionadas."
            }


            txtResultado.text = resultado
        }


        val btnLimpiar = findViewById<Button>(R.id.btnLimpiar)


        btnLimpiar.setOnClickListener {


            txtNombre.setText("")
            txtResultado.text = ""


            chkAlto.isChecked = false
            chkFeo.isChecked = false
            chkListo.isChecked = false
            chkExtravagante.isChecked = false
            chkGuapo.isChecked = false
            chkRaro.isChecked = false
            chkPersistente.isChecked = false
            chkChaparro.isChecked = false
            chkIndependiente.isChecked = false
            chkJusto.isChecked = false
            chkGacho.isChecked = false


            findViewById<android.widget.RadioGroup>(R.id.radioGenero)
                .clearCheck()
        }
    }
}
