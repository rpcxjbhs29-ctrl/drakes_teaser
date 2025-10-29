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
import android.content.pm.ActivityInfo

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
    private lateinit var goblet3Clickable: View
    private lateinit var goblet5Clickable: View

    // --- Pouring Logic State ---
    private var selectedJar: Int? = null // null = none, 3 = jar 1, 5 = jar 2


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level1)

        // Find all UI elements
        goblet3Label = findViewById(R.id.goblet3Label)
        goblet5Label = findViewById(R.id.goblet5Label)
        liquidView3 = findViewById(R.id.liquidView3)
        liquidView5 = findViewById(R.id.liquidView5)
        goblet3Clickable = findViewById(R.id.goblet3Clickable)
        goblet5Clickable = findViewById(R.id.goblet5Clickable)

        val backButton: ImageButton = findViewById(R.id.backButton)
        val fill1Button: Button = findViewById(R.id.fill1Button)
        val fill2Button: Button = findViewById(R.id.fill2Button)
        val empty1Button: Button = findViewById(R.id.empty1Button)
        val empty2Button: Button = findViewById(R.id.empty2Button)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

        // --- Set Listeners ---
        backButton.setOnClickListener { finish() }

        // --- Button Listeners ---
        fill1Button.setOnClickListener {
            goblet3Amount = goblet3Capacity
            deselectAll()
            updateUI()
        }

        fill2Button.setOnClickListener {
            goblet5Amount = goblet5Capacity
            deselectAll()
            updateUI()
        }

        empty1Button.setOnClickListener {
            goblet3Amount = 0
            deselectAll()
            updateUI()
        }

        empty2Button.setOnClickListener {
            goblet5Amount = 0
            deselectAll()
            updateUI()
        }

        // --- Goblet Click Listeners (New Pour Logic) ---
        goblet3Clickable.setOnClickListener {
            handleGobletClick(3)
        }

        goblet5Clickable.setOnClickListener {
            handleGobletClick(5)
        }

        // Initial UI update (run after a short delay for views to get their height)
        goblet3Clickable.post { updateUI() }
    }

    private fun handleGobletClick(jarNumber: Int) {
        if (selectedJar == null) {
            // 1. First click: Select a source jar
            selectedJar = jarNumber
            updateSelectionVisuals()
        } else if (selectedJar == jarNumber) {
            // 2. Clicked the same jar: Deselect
            deselectAll()
        } else {
            // 3. Clicked a different jar: Pour
            pour(from = selectedJar!!, to = jarNumber)
            deselectAll()
            updateUI()
        }
    }

    private fun pour(from: Int, to: Int) {
        if (from == 3 && to == 5) {
            // Pour from 3 to 5
            val spaceIn5 = goblet5Capacity - goblet5Amount
            val amountToPour = min(goblet3Amount, spaceIn5)
            goblet3Amount -= amountToPour
            goblet5Amount += amountToPour
        } else if (from == 5 && to == 3) {
            // Pour from 5 to 3
            val spaceIn3 = goblet3Capacity - goblet3Amount
            val amountToPour = min(goblet5Amount, spaceIn3)
            goblet5Amount -= amountToPour
            goblet3Amount += amountToPour
        }
    }

    private fun deselectAll() {
        selectedJar = null
        updateSelectionVisuals()
    }

    private fun updateSelectionVisuals() {
        // --- This function now handles the "lift" animation ---
        val liftAmount = -60f // Pixels to lift up
        val liftDuration = 150L // Animation time in milliseconds

        // Update activation state for the border (goblet_selector.xml)
        goblet3Clickable.isActivated = (selectedJar == 3)
        goblet5Clickable.isActivated = (selectedJar == 5)

        // Animate Jar 3
        if (selectedJar == 3) {
            goblet3Clickable.animate()
                .translationY(liftAmount)
                .scaleX(1.05f)
                .scaleY(1.05f)
                .setDuration(liftDuration)
                .start()
        } else {
            goblet3Clickable.animate()
                .translationY(0f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(liftDuration)
                .start()
        }

        // Animate Jar 5
        if (selectedJar == 5) {
            goblet5Clickable.animate()
                .translationY(liftAmount)
                .scaleX(1.05f)
                .scaleY(1.05f)
                .setDuration(liftDuration)
                .start()
        } else {
            goblet5Clickable.animate()
                .translationY(0f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(liftDuration)
                .start()
        }
    }

    private fun updateUI() {
        // --- This function now handles the "fill" animation ---
        val fillDuration = 300L // Animation time in milliseconds

        // Update text labels
        goblet3Label.text = "$goblet3Amount / $goblet3Capacity"
        goblet5Label.text = "$goblet5Amount / $goblet5Capacity"

        // Calculate fill percentages
        val liquid3Percent = goblet3Amount.toFloat() / goblet3Capacity.toFloat()
        val liquid5Percent = goblet5Amount.toFloat() / goblet5Capacity.toFloat()

        // Animate the liquid fill (scaleY)
        liquidView3.animate().scaleY(liquid3Percent).setDuration(fillDuration).start()
        liquidView5.animate().scaleY(liquid5Percent).setDuration(fillDuration).start()

        checkWinCondition()
    }

    private fun checkWinCondition() {
        if (goblet5Amount == 4) {
            Toast.makeText(this, "Success! The perfect draught.", Toast.LENGTH_LONG).show()
            deselectAll()
            // Disable buttons to prevent more moves
            goblet3Clickable.isEnabled = false
            goblet5Clickable.isEnabled = false

            // Go back to level select after a short delay
            liquidView5.postDelayed({
                finish()
            }, 1500)
        }
    }
}