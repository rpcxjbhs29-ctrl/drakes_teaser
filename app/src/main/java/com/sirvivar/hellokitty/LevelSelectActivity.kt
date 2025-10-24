package com.sirvivar.hellokitty

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class LevelSelectActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_select)
        supportActionBar?.hide()

        val level1Button: Button = findViewById(R.id.level1Button)
        val backButton: Button = findViewById(R.id.backButton)

        // When "Level 1" is clicked, open the GameActivity
        level1Button.setOnClickListener {
            val gameIntent = Intent(this, GameActivity::class.java)
            startActivity(gameIntent)
        }

        // When "Back" is clicked, return to the main menu
        backButton.setOnClickListener {
            finish() // Closes this screen
        }
    }
}