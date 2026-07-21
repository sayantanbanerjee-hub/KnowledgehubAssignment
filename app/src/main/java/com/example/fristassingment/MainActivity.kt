package com.example.fristassingment

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val button = findViewById<Button>(R.id.btngo)

        button.setOnClickListener {
            val intent = Intent(applicationContext, screen2activity::class.java)
            startActivity(intent)
        }
    }
}