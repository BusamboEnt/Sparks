package com.sparks.app

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.sparks.app.databinding.ActivityMainBinding

/**
 * MainActivity - The single activity for the Sparks app.
 *
 * This app helps the user (Cora) stay connected socially by suggesting
 * small social "sparks" based on the time of day entered.
 *
 * Features:
 * - Text input for time of day
 * - Suggestion display using if-else logic
 * - Reset button to clear the interface
 * - Input validation with motivating error messages
 *
 * Author: Sparks App
 * Reference: Android Kotlin documentation - https://developer.android.com/kotlin
 */
class MainActivity : AppCompatActivity() {

    // View binding reference for clean, type-safe view access
    private lateinit var binding: ActivityMainBinding

    // Tag used for all log messages in this activity
    private val TAG = "SparksApp"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the layout using View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Log app launch
        Log.i(TAG, "Sparks app launched successfully.")

        // Set up the "Get Spark" button click listener
        binding.btnGetSpark.setOnClickListener {
            handleGetSpark()
        }

        // Set up the "Reset" button click listener
        binding.btnReset.setOnClickListener {
            handleReset()
            Log.d(TAG, "Reset button pressed – interface cleared.")
        }
    }

    /**
     * Reads the user's time-of-day input, determines the appropriate
     * social spark suggestion using if-else logic, and displays it.
     *
     * Handles:
     * - Blank input
     * - Unrecognised input
     * - All 6 defined time-of-day categories
     */
    private fun handleGetSpark() {
        // Read and normalise the input (trim whitespace, lowercase for comparison)
        val rawInput = binding.etTimeOfDay.text.toString().trim()
        val input = rawInput.lowercase()

        Log.d(TAG, "User entered time of day: '$rawInput'")

        // Validate: check for empty input
        if (input.isEmpty()) {
            Log.e(TAG, "Input was empty – prompting user to enter a time of day.")
            showError(getString(R.string.error_empty_input))
            return
        }

        /*
         * Use if-else statements to match the user's input to a predefined spark.
         * The matching is case-insensitive (we already lowercased the input above).
         * Reference: Assignment requirement – Social Spark Suggestion Logic (Section 2)
         */
        val spark: String? = if (input.contains("morning") && input.contains("mid")) {
            // Mid-morning check must come before general "morning" to avoid mismatching
            getString(R.string.spark_mid_morning)
        } else if (input.contains("morning")) {
            getString(R.string.spark_morning)
        } else if (input.contains("snack") || (input.contains("afternoon") && input.contains("snack"))) {
            getString(R.string.spark_afternoon_snack)
        } else if (input.contains("afternoon")) {
            getString(R.string.spark_afternoon)
        } else if (input.contains("dinner") && (input.contains("after") || input.contains("night"))) {
            getString(R.string.spark_after_dinner)
        } else if (input.contains("dinner")) {
            getString(R.string.spark_dinner)
        } else if (input.contains("night") || input.contains("evening")) {
            getString(R.string.spark_after_dinner)
        } else {
            // Input did not match any defined time of day
            null
        }

        if (spark != null) {
            // Successfully matched – show the spark suggestion
            Log.d(TAG, "Spark found for input '$rawInput': $spark")
            showSpark(spark)
        } else {
            // No match found – show a motivating error
            Log.e(TAG, "No spark found for input: '$rawInput' – prompting user.")
            showError(getString(R.string.error_unrecognised_input))
        }
    }

    /**
     * Displays a successfully matched spark suggestion in the result card.
     * @param spark The suggestion text to display.
     */
    private fun showSpark(spark: String) {
        binding.tvSuggestion.text = spark
        binding.tvSuggestion.setTextColor(getColor(R.color.text_suggestion))
        binding.cardResult.visibility = android.view.View.VISIBLE
        binding.tvErrorMessage.visibility = android.view.View.GONE
    }

    /**
     * Displays a constructive error message below the input field.
     * @param message The error message to display.
     */
    private fun showError(message: String) {
        binding.tvErrorMessage.text = message
        binding.tvErrorMessage.visibility = android.view.View.VISIBLE
        binding.cardResult.visibility = android.view.View.GONE
    }

    /**
     * Resets the UI to its initial state:
     * - Clears the text input
     * - Hides the suggestion card
     * - Hides any error messages
     */
    private fun handleReset() {
        binding.etTimeOfDay.text.clear()
        binding.cardResult.visibility = android.view.View.GONE
        binding.tvErrorMessage.visibility = android.view.View.GONE
        binding.tvSuggestion.text = ""
    }
}
