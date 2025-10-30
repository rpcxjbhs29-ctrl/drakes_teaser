package com.sirvivar.hellokitty.levels

import android.content.pm.ActivityInfo
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import com.sirvivar.hellokitty.BaseActivity
import com.sirvivar.hellokitty.R

class Level4Activity : BaseActivity() {

    // Correct answers
    private val CORRECT_BLOOD = 2
    private val CORRECT_BAT = 3
    private val CORRECT_MOON = 2

    // UI Views
    private lateinit var bloodInput: EditText
    private lateinit var batInput: EditText
    private lateinit var moonInput: EditText
    private lateinit var unlockButton: Button
    private lateinit var backButton: ImageButton

    private var hasWon = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level4)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

        // Find views
        bloodInput = findViewById(R.id.bloodInput)
        batInput = findViewById(R.id.batInput)
        moonInput = findViewById(R.id.moonInput)
        unlockButton = findViewById(R.id.unlockButton)
        backButton = findViewById(R.id.backButton)

        // Set listeners
        backButton.setOnClickListener { finish() }
        unlockButton.setOnClickListener { checkSolution() }
    }

    private fun checkSolution() {
        if (hasWon) return

        // Get values, using toIntOrNull to avoid crashes
        val bloodGuess = bloodInput.text.toString().toIntOrNull()
        val batGuess = batInput.text.toString().toIntOrNull()
        val moonGuess = moonInput.text.toString().toIntOrNull()

        // Check if all answers are correct
        if (bloodGuess == CORRECT_BLOOD &&
            batGuess == CORRECT_BAT &&
            moonGuess == CORRECT_MOON) {
            winGame()
        } else {
            Toast.makeText(this, "The door remains locked...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun winGame() {
        hasWon = true
        Toast.makeText(this, "The door creaks open! You solved it!", Toast.LENGTH_LONG).show()

        // Disable inputs
        bloodInput.isEnabled = false
        batInput.isEnabled = false
        moonInput.isEnabled = false
        unlockButton.isEnabled = false

        // Go back to level select after a delay
        unlockButton.postDelayed({
            finish()
        }, 2000)
    }
}