package com.dam.marcacionpro.presentation.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.dam.marcacionpro.R
import com.dam.marcacionpro.data.AppDatabase
//import com.dam.marcacionpro.presentation.view.adapter.AsistenciaAdapter

class HistorialActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historial)

        val recycler =
            findViewById<RecyclerView>(R.id.recycler)

        recycler.layoutManager =
            LinearLayoutManager(this)

        val lista =
            AppDatabase.getDatabase(this)
                .asistenciaDao()
                .obtenerHistorial()

        //recycler.adapter =
            //AsistenciaAdapter(lista)
    }
}