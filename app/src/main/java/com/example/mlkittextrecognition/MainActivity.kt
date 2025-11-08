package com.example.mlkittextrecognition

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.mlkittextrecognition.nav.AppNavigation
import com.example.mlkittextrecognition.ui.theme.MLKitTextRecognitionTheme

/**
 * MainActivity - Application entry point
 *
 * This activity:
 * 1. Inherits from ComponentActivity (required for Compose)
 * 2. Configures Material3 theme
 * 3. Launches navigation system
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent {} replaces setContentView() in Compose
        setContent {
            // Apply app's custom theme
            MLKitTextRecognitionTheme {
                // Surface = base container with background color
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Launch navigation system
                    // AppNavigation manages transitions between screens
                    AppNavigation()
                }
            }
        }
    }
}