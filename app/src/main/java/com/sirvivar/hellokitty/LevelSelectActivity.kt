package com.sirvivar.hellokitty

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import com.sirvivar.hellokitty.levels.Level1Activity // Check this import

class LevelSelectActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_select)

        val level1Button: Button = findViewById(R.id.level1Button)
        val backButton: ImageButton = findViewById(R.id.backButton)

        level1Button.setOnClickListener {
            // Make sure this line points to Level1Activity
            val gameIntent = Intent(this, Level1Activity::class.java)
            startActivity(gameIntent)
        }

        backButton.setOnClickListener {
            finish()
        }
    }
}