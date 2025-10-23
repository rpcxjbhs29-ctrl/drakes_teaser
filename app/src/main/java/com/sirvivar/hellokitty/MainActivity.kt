package com.sirvivar.hellokitty // This matches your project structure

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set the layout for this activity
        // This will look for "activity_main.xml" in your "res/layout" folder
        setContentView(R.layout.activity_main)
        supportActionBar?.hide()

        // Find the buttons from the layout file using their IDs
        val startButton: Button = findViewById(R.id.startButton)
        val optionsButton: Button = findViewById(R.id.optionsButton)
        val exitButton: Button = findViewById(R.id.exitButton)

        // Set what happens when the "Start Game" button is clicked
        // In Kotlin, we can use a simpler lambda expression
        startButton.setOnClickListener {
            // Create an Intent to open the Game Activity
            // You will need to create a "GameActivity.kt" and "activity_game.xml"
            // val gameIntent = Intent(this, GameActivity::class.java)
            // startActivity(gameIntent)

            // For now, we'll just show a placeholder message
            Toast.makeText(this, "Starting game...", Toast.LENGTH_SHORT).show()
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


