package com.ies.iax.laboratorio
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLaboratorio1 = findViewById<Button>(R.id.btnLaboratorio1)
        val btnLaboratorio2 = findViewById<Button>(R.id.btnLaboratorio2)

        btnLaboratorio1.setOnClickListener {
            val intent = Intent(this, Lab1Activity::class.java)
            startActivity(intent)
        }

        btnLaboratorio2.setOnClickListener {
            //val intent = Intent(this, Laboratorio2Activity::class.java)
            //startActivity(intent)
        }
    }
}