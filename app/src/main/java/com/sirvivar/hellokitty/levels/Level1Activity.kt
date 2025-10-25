package com.sirvivar.hellokitty.levels

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import com.sirvivar.hellokitty.BaseActivity
import com.sirvivar.hellokitty.R
import java.lang.Integer.min

// Inherit from BaseActivity to be full-screen
class Level1Activity : BaseActivity() {

    // --- Goblet State ---
    private var goblet3Amount = 0
    private var goblet5Amount = 0
    private val goblet3Capacity = 3
    private val goblet5Capacity = 5

    // --- UI Views ---
    private lateinit var goblet3Label: TextView
    private lateinit var goblet5Label: TextView
    private lateinit var liquidView3: View
    private lateinit var liquidView5: View
    private lateinit var liquidView3Container: View
    private lateinit var liquidView5Container: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level1)

        // Find all UI elements
        goblet3Label = findViewById(R.id.goblet3Label)
        goblet5Label = findViewById(R.id.goblet5Label)
        liquidView3 = findViewById(R.id.liquidView3)
        liquidView5 = findViewById(R.id.liquidView5)
        liquidView3Container = liquidView3.parent as View
        liquidView5Container = liquidView5.parent as View

        val backButton: ImageButton = findViewById(R.id.backButton)
        val fill3Button: Button = findViewById(R.id.fill3Button)
        val fill5Button: Button = findViewById(R.id.fill5Button)
        val empty3Button: Button = findViewById(R.id.empty3Button)
        val empty5Button: Button = findViewById(R.id.empty5Button)
        val pour3to5Button: Button = findViewById(R.id.pour3to5Button)
        val pour5to3Button: Button = findViewById(R.id.pour5to3Button)

        // --- Set Listeners ---
        backButton.setOnClickListener { finish() }

        fill3Button.setOnClickListener {
            goblet3Amount = goblet3Capacity
            updateUI()
        }

        fill5Button.setOnClickListener {
            goblet5Amount = goblet5Capacity
            updateUI()
        }

        empty3Button.setOnClickListener {
            goblet3Amount = 0
            updateUI()
        }

        empty5Button.setOnClickListener {
            goblet5Amount = 0
            updateUI()
        }

        pour3to5Button.setOnClickListener {
            val spaceIn5 = goblet5Capacity - goblet5Amount
            val amountToPour = min(goblet3Amount, spaceIn5)
            goblet3Amount -= amountToPour
            goblet5Amount += amountToPour
            updateUI()
        }

        pour5to3Button.setOnClickListener {
            val spaceIn3 = goblet3Capacity - goblet3Amount
            val amountToPour = min(goblet5Amount, spaceIn3)
            goblet5Amount -= amountToPour
            goblet3Amount += amountToPour
            updateUI()
        }

        // Initial UI update
        updateUI()
    }

    private fun updateUI() {
        // Update text labels
        goblet3Label.text = "$goblet3Amount / $goblet3Capacity"
        goblet5Label.text = "$goblet5Amount / $goblet5Capacity"

        // Update liquid heights
        val liquid3Percent = goblet3Amount.toFloat() / goblet3Capacity.toFloat()
        val liquid5Percent = goblet5Amount.toFloat() / goblet5Capacity.toFloat()

        liquidView3.layoutParams.height = (liquidView3Container.height * liquid3Percent).toInt()
        liquidView5.layoutParams.height = (liquidView5Container.height * liquid5Percent).toInt()

        // Redraw the views
        liquidView3.requestLayout()
        liquidView5.requestLayout()

        checkWinCondition()
    }

    private fun checkWinCondition() {
        // Win if either goblet has exactly 4 units
        if (goblet5Amount == 4 || goblet3Amount == 4) {
            Toast.makeText(this, "Success! The perfect draught.", Toast.LENGTH_LONG).show()
            // Go back to level select after a short delay
            liquidView5.postDelayed({
                finish()
            }, 1500)
        }
    }
}