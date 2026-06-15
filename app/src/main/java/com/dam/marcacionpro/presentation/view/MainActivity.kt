package com.dam.marcacionpro.presentation.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.dam.marcacionpro.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val correo =
            findViewById<EditText>(R.id.edtCorreo)

        val password =
            findViewById<EditText>(R.id.edtPassword)

        val ingresar =
            findViewById<Button>(R.id.btnIngresar)

        ingresar.setOnClickListener {

            val email = correo.text.toString()
            val clave = password.text.toString()

            if(email.isEmpty() || clave.isEmpty()){

                Toast.makeText(
                    this,
                    "Complete los campos",
                    Toast.LENGTH_SHORT
                ).show()

            }else if(
                email == "admin@marcacionpro.com" &&
                clave == "123456"
            ){

                Toast.makeText(
                    this,
                    "Bienvenido",
                    Toast.LENGTH_SHORT
                ).show()

                startActivity(
                    Intent(
                        this,
                        MenuActivity::class.java
                    )
                )

            }else{

                Toast.makeText(
                    this,
                    "Usuario o contraseña incorrectos",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}