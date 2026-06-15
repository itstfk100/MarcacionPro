package com.dam.marcacionpro.presentation.view

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.dam.marcacionpro.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import android.content.Intent

class MenuActivity : AppCompatActivity() {

    private var contador = 0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val btnMarcar = findViewById<Button>(R.id.btnMarcar)
        val btnCerrarSesion = findViewById<Button>(R.id.btnCerrarSesion)
        val txtEntrada = findViewById<TextView>(R.id.txtEntrada)
        val txtSalida = findViewById<TextView>(R.id.txtSalida)
        val txtInicioRefri = findViewById<TextView>(R.id.txtInicioRefri)
        val txtFinRefri = findViewById<TextView>(R.id.txtFinRefri)

        val txtFecha = findViewById<TextView>(R.id.txtFecha)
        val txtHoraActual = findViewById<TextView>(R.id.txtHoraActual)

        txtFecha.text =
            SimpleDateFormat(
                "dd/MM/yyyy",
                Locale.getDefault()
            ).format(Date())

        val handler = Handler(Looper.getMainLooper())

        val runnable = object : Runnable {

            override fun run() {

                txtHoraActual.text =
                    SimpleDateFormat(
                        "HH:mm:ss",
                        Locale.getDefault()
                    ).format(Date())

                handler.postDelayed(this, 1000)
            }
        }

        handler.post(runnable)

        btnMarcar.setOnClickListener {

            val hora =
                SimpleDateFormat(
                    "HH:mm:ss",
                    Locale.getDefault()
                ).format(Date())

            when (contador) {

                0 -> {
                    txtEntrada.text = hora

                    Toast.makeText(
                        this,
                        "Entrada registrada",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                1 -> {
                    txtInicioRefri.text = hora

                    Toast.makeText(
                        this,
                        "Inicio de refrigerio registrado",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                2 -> {
                    txtFinRefri.text = hora

                    Toast.makeText(
                        this,
                        "Fin de refrigerio registrado",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                3 -> {
                    txtSalida.text = hora

                    Toast.makeText(
                        this,
                        "Salida registrada",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                else -> {

                    Toast.makeText(
                        this,
                        "Todas las marcaciones del día ya fueron registradas",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }

            contador++
        }

        btnCerrarSesion.setOnClickListener {

            Toast.makeText(
                this,
                "Sesión cerrada",
                Toast.LENGTH_SHORT
            ).show()

            startActivity(
                Intent(
                    this,
                    MainActivity::class.java
                )
            )

            finish()
        }
    }
}