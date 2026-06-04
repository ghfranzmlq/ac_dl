package com.example.minimaliconpack

import android.os.Bundle
import androidx.activity.ComponentActivity



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // No UI needed for icon pack
        finish() // Immediately close if somehow launched
    }
}

