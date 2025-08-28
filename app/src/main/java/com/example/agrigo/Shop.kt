package com.example.agrigo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Shop : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_shop)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //fertilizer button
        // Login to Main Screen button
        val fertilizerButton = findViewById<Button>(R.id.fertilizer)
        fertilizerButton.setOnClickListener {
            val intent = Intent(this, Fertilizer::class.java)
            startActivity(intent)
        }

        //pestiside button

        val pestisidesButton = findViewById<Button>(R.id.pestisides)
        pestisidesButton.setOnClickListener {
            val intent = Intent(this, Pestisides::class.java)
            startActivity(intent)
        }

        //Nets button

        val netsButton = findViewById<Button>(R.id.nets)
        netsButton.setOnClickListener {
            val intent = Intent(this, Nets::class.java)
            startActivity(intent)
        }

        //Nets button

        val equiqmentButton = findViewById<Button>(R.id.equiqment)
        equiqmentButton.setOnClickListener {
            val intent = Intent(this, Equiqment::class.java)
            startActivity(intent)
        }
    }
}