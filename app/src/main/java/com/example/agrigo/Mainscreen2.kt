package com.example.agrigo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Mainscreen2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_mainscreen2)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Button to Profile
        val profileButton = findViewById<Button>(R.id.pFle)
        profileButton.setOnClickListener {
            val intent = Intent(this, Profile::class.java)
            startActivity(intent)
        }

        // Button to Weather
        val weatherButton = findViewById<Button>(R.id.cLi)
        weatherButton.setOnClickListener {
            val intent = Intent(this, Weather::class.java)
            startActivity(intent)
        }

        // Button to Shop
        val shopButton = findViewById<Button>(R.id.sHop)
        shopButton.setOnClickListener {   // ✅ Correct button
            val intent = Intent(this, Shop::class.java)
            startActivity(intent)
        }
    }
}
