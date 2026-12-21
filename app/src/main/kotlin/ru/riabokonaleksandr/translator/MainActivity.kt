package ru.riabokonaleksandr.translator

import android.app.Activity
import android.os.Bundle

/**
 * Minimal launcher screen for the first infrastructure stage.
 * Translation features are intentionally not implemented yet.
 */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
