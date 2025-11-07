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
 * MainActivity - Point d'entrée de l'application
 *
 * Cette activité:
 * 1. Hérite de ComponentActivity (requis pour Compose)
 * 2. Configure le thème Material3
 * 3. Lance le système de navigation
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent {} remplace setContentView() en Compose
        setContent {
            // Applique le thème personnalisé de l'app
            MLKitTextRecognitionTheme {
                // Surface = conteneur de base avec couleur de fond
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Lance le système de navigation
                    // AppNavigation gère les transitions entre écrans
                    AppNavigation()
                }
            }
        }
    }
}