package com.sirvivar.hellokitty

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

// Make this an abstract class so only its children can be used
abstract class BaseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // This code block makes the activity full-screen
        val windowInsetsController =
            WindowCompat.getInsetsController(window, window.decorView)
        // Hide the system bars (status bar and navigation bar)
        windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
        // Keep them hidden even when the user swipes from the edge
        windowInsetsController.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    }
}