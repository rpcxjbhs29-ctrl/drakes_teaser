package com.sirvivar.hellokitty // This matches your project structure

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import android.content.pm.ActivityInfo

class MainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

        setContentView(R.layout.activity_main)


        // Find the buttons from the layout file using their IDs
        val startButton: TextView = findViewById(R.id.startButton)
        val optionsButton: TextView = findViewById(R.id.optionsButton)
        val exitButton: TextView = findViewById(R.id.exitButton)

        // Set what happens when the "Start Game" button is clicked
        // In Kotlin, we can use a simpler lambda expression
        startButton.setOnClickListener {
            val levelSelectIntent = Intent(this, LevelSelectActivity::class.java)
            startActivity(levelSelectIntent)
        }

        // Set what happens when the "Options" button is clicked
        optionsButton.setOnClickListener {
            // You would open an OptionsActivity here
            // val optionsIntent = Intent(this, OptionsActivity::class.java)
            // startActivity(optionsIntent)

            // Placeholder message
            Toast.makeText(this, "Options clicked!", Toast.LENGTH_SHORT).show()
        }

        // Set what happens when the "Exit" button is clicked
        exitButton.setOnClickListener {
            // Close the app
            finish()
        }
    }
}