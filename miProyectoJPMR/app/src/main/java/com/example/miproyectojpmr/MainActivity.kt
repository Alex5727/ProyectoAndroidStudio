package com.example.miproyectojpmr

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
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
        val ctUsuario:EditText=findViewById(R.id.ctUsuario)
        val ctPassword:EditText=findViewById(R.id.ctPassword)
        val btnAcceder:Button=findViewById(R.id.btnAcceder)

        btnAcceder.setOnClickListener{
            if (ctUsuario.text.toString()=="admin")
            {
                if(ctPassword.text.toString()=="12345")
                {
                    val intento= Intent(this, Principal::class.java)
                    startActivity(intento)
                }
                else{
                    Toast.makeText(this, "Contraseña incorrecto", Toast.LENGTH_SHORT).show()
                }
            }else{
                Toast.makeText(this, "Usuario incorrecto", Toast.LENGTH_SHORT).show()
            }
        }
    }
}