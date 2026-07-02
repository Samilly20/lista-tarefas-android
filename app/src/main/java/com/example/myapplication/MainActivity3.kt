package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity3 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)

        val txtSalva = findViewById<TextView>(R.id.txtSalva)
        val btnExcluir = findViewById<Button>(R.id.btnExcluir)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar3)

        val tarefa = intent.getStringExtra("tarefa") ?: ""

        txtSalva.text = "📋 $tarefa"

        btnExcluir.setOnClickListener {

            val prefs = getSharedPreferences("tarefas", MODE_PRIVATE)

            val lista = prefs.getStringSet("listaTarefas", mutableSetOf())!!.toMutableSet()

            lista.remove(tarefa)

            prefs.edit()
                .putStringSet("listaTarefas", lista)
                .apply()

            val serviceIntent = Intent(this, MeuService::class.java)
            startService(serviceIntent)

            finish()

        }

        btnVoltar.setOnClickListener {
            finish()
        }

    }
}