package com.sirvivar.hellokitty

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)
        supportActionBar?.hide()

        val backButton: Button = findViewById(R.id.backButton)
        val choiceButton1: Button = findViewById(R.id.choiceButton1)

        // Set listener for the back button to return to the main menu
        backButton.setOnClickListener {
            finish() // Closes this activity and returns to the previous one
        }

        // Placeholder action for the choice button
        choiceButton1.setOnClickListener {
            Toast.makeText(this, "You move towards the sound...", Toast.LENGTH_SHORT).show()
        }
    }
}