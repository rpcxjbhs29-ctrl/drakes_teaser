package com.sirvivar.hellokitty

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.content.pm.ActivityInfo
import android.widget.TextView
import com.sirvivar.hellokitty.levels.Level1Activity
import com.sirvivar.hellokitty.levels.Level2Activity
import com.sirvivar.hellokitty.levels.Level3Activity
import com.sirvivar.hellokitty.levels.Level4Activity

class LevelSelectActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        setContentView(R.layout.activity_level_select)


        val level1Button: TextView = findViewById(R.id.level1Button)
        val level2Button: TextView = findViewById(R.id.level2Button)
        val level3Button: TextView = findViewById(R.id.level3Button)
        val level4Button: TextView = findViewById(R.id.level4Button)
        val backButton: ImageButton = findViewById(R.id.backButton)

        level1Button.setOnClickListener {
            // Make sure this line points to Level1Activity
            val gameIntent = Intent(this, Level1Activity::class.java)
            startActivity(gameIntent)
        }

        // Add listener for level 2 button
        level2Button.setOnClickListener {
            val gameIntent = Intent(this, Level2Activity::class.java)
            startActivity(gameIntent)
        }

        level3Button.setOnClickListener {
            val gameIntent = Intent(this, Level3Activity::class.java)
            startActivity(gameIntent)
        }

        level4Button.setOnClickListener {
            val gameIntent = Intent(this, Level4Activity::class.java)
            startActivity(gameIntent)
        }


        backButton.setOnClickListener {
            finish()
        }
    }
}