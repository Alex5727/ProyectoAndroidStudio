package com.example.myapp2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val ctNum1:EditText=findViewById(R.id.ctNum1)
        val ctNum2:EditText=findViewById(R.id.ctNum2)
        val btnCalcular:Button=findViewById(R.id.btnCalcular)
        val ctResultado:TextView=findViewById(R.id.ctResultado)

        btnCalcular.setOnClickListener{
            try {
                val n1=ctNum1.text.toString().toLong()
                val n2=ctNum2.text.toString().toLong()
                val res=n1+n2
                ctResultado.text =res.toString()
            }catch (error:Exception)
            {
                ctResultado.text="Por favor introduzca un número valido"
            }


        }
    }
}