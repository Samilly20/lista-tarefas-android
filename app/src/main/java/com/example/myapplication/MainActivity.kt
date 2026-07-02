package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtTarefa = findViewById<EditText>(  R.id.edtTarefa)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)
        val btnVer = findViewById<Button>(R.id.btnVer)

        val prefs = getSharedPreferences("tarefas", MODE_PRIVATE)

        btnSalvar.setOnClickListener {

            val tarefa = edtTarefa.text.toString().trim()

            if (tarefa.isEmpty()) {
                Toast.makeText(this, "Digite uma tarefa!", Toast.LENGTH_SHORT).show()
            } else {

                val lista = prefs.getStringSet("listaTarefas", mutableSetOf())!!.toMutableSet()

                lista.add(tarefa)

                prefs.edit()
                    .putStringSet("listaTarefas", lista)
                    .apply()

                edtTarefa.text.clear()

                Toast.makeText(this, "Tarefa adicionada!", Toast.LENGTH_SHORT).show()
            }
        }

        btnVer.setOnClickListener {

            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }
    }
}