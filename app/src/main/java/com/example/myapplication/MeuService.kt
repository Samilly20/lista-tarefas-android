package com.example.myapplication

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.widget.Toast

class MeuService : Service() {

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        Toast.makeText(
            this,
            "Tarefa excluída com sucesso!",
            Toast.LENGTH_SHORT
        ).show()

        stopSelf()

        return START_NOT_STICKY
    }
}