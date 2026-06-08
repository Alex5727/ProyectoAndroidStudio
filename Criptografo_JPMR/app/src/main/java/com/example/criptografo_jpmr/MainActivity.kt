package com.example.criptografo_jpmr
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val rgGenero = findViewById<RadioGroup>(R.id.rgGenero)
        val rbHombre = findViewById<RadioButton>(R.id.rbHombre)
        val rbMujer = findViewById<RadioButton>(R.id.rbMujer)
        val btnLimpiar = findViewById<Button>(R.id.btnLimpiar)
        val btnCriticar = findViewById<Button>(R.id.btnCriticar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        val checkBoxes = listOf(
            findViewById<CheckBox>(R.id.cbAtento),
            findViewById<CheckBox>(R.id.cbFeo),
            findViewById<CheckBox>(R.id.cbAlto),
            findViewById<CheckBox>(R.id.cbInteligente),
            findViewById<CheckBox>(R.id.cbGuapo),
            findViewById<CheckBox>(R.id.cbAsertivo),
            findViewById<CheckBox>(R.id.cbPersistente),
            findViewById<CheckBox>(R.id.cbChaparro),
            findViewById<CheckBox>(R.id.cbIndependiente),
            findViewById<CheckBox>(R.id.cbJusto),
            findViewById<CheckBox>(R.id.cbGacho),
            findViewById<CheckBox>(R.id.cbRaro)
        )

        btnCriticar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()

            if (nombre.isEmpty()) {
                Toast.makeText(this, "Por favor, escribe un nombre", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (rgGenero.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Por favor, selecciona un género", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val esMujer = rbMujer.isChecked
            val adjetivosSeleccionados = mutableListOf<String>()

            for (cb in checkBoxes) {
                if (cb.isChecked) {
                    var textoAdjetivo = cb.text.toString()

                    if (esMujer && textoAdjetivo.endsWith("O")) {
                        textoAdjetivo = textoAdjetivo.dropLast(1) + "A"
                    }

                    adjetivosSeleccionados.add(textoAdjetivo)
                }
            }


            if (adjetivosSeleccionados.isEmpty()) {
                tvResultado.text = "$nombre NO TIENE CUALIDADES."
            } else {
                val textoAdjetivosFormateado = when (adjetivosSeleccionados.size) {
                    1 -> adjetivosSeleccionados[0]
                    else -> {
                        val ultimos = adjetivosSeleccionados.dropLast(1).joinToString(", ")
                        val elUltimo = adjetivosSeleccionados.last()
                        "$ultimos Y $elUltimo"
                    }
                }

                // Mostrar el resultado en MAYÚSCULAS tal cual la imagen
                val resultadoFinal = "$nombre $textoAdjetivosFormateado."
                tvResultado.text = resultadoFinal.uppercase()
            }
        }

        // 3. Lógica del Botón LIMPIAR
        btnLimpiar.setOnClickListener {
            etNombre.text.clear()
            rgGenero.clearCheck()
            for (cb in checkBoxes) {
                cb.isChecked = false
            }
            tvResultado.text = "AQUÍ SE MOSTRARÁ LA CRÍTICA..."
        }
    }
}