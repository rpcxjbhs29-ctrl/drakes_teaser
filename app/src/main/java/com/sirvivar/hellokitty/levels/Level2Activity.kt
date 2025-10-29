package com.sirvivar.hellokitty.levels

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.Toast
import com.sirvivar.hellokitty.BaseActivity
import com.sirvivar.hellokitty.R
import android.content.pm.ActivityInfo

class Level2Activity : BaseActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var accelerometer: Sensor? = null

    // This now matches the XML
    private lateinit var batTreeImageView: ImageView

    private var isWon = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level2)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

        // Find the UI elements
        batTreeImageView = findViewById(R.id.batTreeImageView)
        val backButton: ImageButton = findViewById(R.id.backButton) // Find the back button
        backButton.setOnClickListener { finish() }

        // Initialize sensor manager
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        if (accelerometer == null) {
            Toast.makeText(this, "Device does not have an accelerometer!", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        accelerometer?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_UI)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (isWon || event?.sensor?.type != Sensor.TYPE_ACCELEROMETER) {
            return
        }

        val yAxis = event.values[1]

        if (yAxis < -8.0f) {
            // Phone is upside down. Set sleeping image and win.
            // (Assumes you have a drawable named 'bat_sleeping')
            batTreeImageView.setImageResource(R.drawable.bat_closed)
            winGame()

        } else if (yAxis > 8.0f) {
            // Phone is right-side up. Set open-eye image.
            batTreeImageView.setImageResource(R.drawable.bat_open)
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // Not needed for this level
    }

    private fun winGame() {
        if (isWon) return // Only win once
        isWon = true

        Toast.makeText(this, "The bat is comfortably asleep... 🦇", Toast.LENGTH_LONG).show()

        // Use the ImageView for the delay
        batTreeImageView.postDelayed({
            finish()
        }, 2000)
    }
}