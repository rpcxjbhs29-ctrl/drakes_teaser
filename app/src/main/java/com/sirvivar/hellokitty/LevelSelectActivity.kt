package com.sirvivar.hellokitty

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class LevelSelectActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_select)
        supportActionBar?.hide()




        // 1. FIRST, declare your variables by finding them in the layout.
        val level1Button: Button = findViewById(R.id.level1Button)
        val backButton: ImageButton = findViewById(R.id.backButton)

        // 2. THEN, you can use those variables to set listeners.
        level1Button.setOnClickListener {
            val gameIntent = Intent(this, GameActivity::class.java)
            startActivity(gameIntent)
        }

        backButton.setOnClickListener {
            finish()
        }
    }
}