package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView

class MainActivity2 : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private lateinit var lista: MutableList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)
        listView = findViewById(R.id.listViewTarefas)

        carregarLista()

        listView.setOnItemClickListener { _, _, position, _ ->

            val intent = Intent(this, MainActivity3::class.java)
            intent.putExtra("tarefa", lista[position])
            startActivity(intent)

        }

        btnVoltar.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        carregarLista()
    }

    private fun carregarLista() {

        val prefs = getSharedPreferences("tarefas", MODE_PRIVATE)

        lista = prefs.getStringSet("listaTarefas", mutableSetOf())!!
            .toMutableList()

        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            lista
        )

        listView.adapter = adapter
    }
}