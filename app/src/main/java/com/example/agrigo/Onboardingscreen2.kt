package com.example.agrigo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Onboardingscreen2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboardingscreen2)

        // Handle window insets for edge-to-edge layout
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Call the function to set up button click
        setupNextButton()
    }

    private fun setupNextButton() {
        // Make sure your Next button has this ID in XML
        val nextButton = findViewById<Button>(R.id.btnNext1)
        nextButton.setOnClickListener {
            // Navigate to Onboardingscreen3
            val intent = Intent(this, Onboardingscreen3::class.java)
            startActivity(intent)
        }
    }
}
