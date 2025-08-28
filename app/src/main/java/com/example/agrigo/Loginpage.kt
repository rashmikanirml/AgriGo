package com.example.agrigo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Loginpage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_loginpage)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Setup "Create Account" text click
        val nextTextView = findViewById<TextView>(R.id.crtAct)
        nextTextView.setOnClickListener {
            val intent = Intent(this, Createaccount::class.java)
            startActivity(intent)
        }

        // Login to Main Screen button
        val nextButton = findViewById<Button>(R.id.mN1)
        nextButton.setOnClickListener {
            val intent = Intent(this, Mainscreen::class.java)
            startActivity(intent)
        }
    }
}
