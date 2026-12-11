package com.vrtecnologias.prontocheck.ui.acerca

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.vrtecnologias.prontocheck.R


import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Button
import android.widget.Toast

class AcercaDeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_acerca_de)

        val btnContactar = findViewById<Button>(R.id.btnContactar)

        btnContactar.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse(
                    "mailto:vrtecnologias.soporte@gmail.com"
                )
                putExtra(
                    Intent.EXTRA_SUBJECT,
                    "Soporte de ProntoCheck"
                )
            }

            try {
                startActivity(intent)
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(
                    this,
                    "No hay una aplicación de correo instalada",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
