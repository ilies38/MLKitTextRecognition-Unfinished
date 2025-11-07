package com.example.mlkittextrecognition.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mlkittextrecognition.screens.CameraScreen
import com.example.mlkittextrecognition.screens.HomeScreen
import com.example.mlkittextrecognition.screens.ResultScreen

/**
 * Routes de navigation - constantes pour éviter les fautes de frappe
 */
object NavRoutes {
    const val HOME = "home"
    const val CAMERA = "camera"
    const val RESULT = "result/{recognizedText}"  // {param} = paramètre dynamique

    // Fonction helper pour créer l'URL du ResultScreen avec le texte
    fun resultWithText(text: String): String {
        return "result/${text}"
    }
}

/**
 * AppNavigation - Gère la navigation entre les écrans
 *
 * Fonctionnement:
 * 1. NavController = "télécommande" pour changer d'écran
 * 2. NavHost = conteneur qui affiche l'écran actuel
 * 3. composable() = définit chaque écran et sa route
 */
@Composable
fun AppNavigation() {
    // rememberNavController = crée et conserve le NavController
    // "remember" évite de recréer à chaque recomposition
    val navController = rememberNavController()

    // NavHost = point de montage pour la navigation
    NavHost(
        navController = navController,
        startDestination = NavRoutes.HOME  // Écran de départ
    ) {
        // Écran 1: Home (accueil)
        composable(route = NavRoutes.HOME) {
            HomeScreen(
                // Callback pour naviguer vers la caméra
                onNavigateToCamera = {
                    navController.navigate(NavRoutes.CAMERA)
                },
                // Callback pour charger une image et l'analyser directement
                onLoadFromGallery = { imageUri ->
                    // Analyser l'image directement
                    val context = navController.context
                    com.example.mlkittextrecognition.ml.TextAnalyzer.analyzeImage(
                        context = context,
                        imageUri = imageUri,
                        onSuccess = { recognizedText ->
                            val encodedText = java.net.URLEncoder.encode(
                                recognizedText,
                                "UTF-8"
                            )
                            navController.navigate(NavRoutes.resultWithText(encodedText))
                        },
                        onFailure = { exception ->
                            // En cas d'erreur, naviguer vers ResultScreen avec message d'erreur
                            val errorMsg = "Erreur: ${exception.message}"
                            val encodedText = java.net.URLEncoder.encode(errorMsg, "UTF-8")
                            navController.navigate(NavRoutes.resultWithText(encodedText))
                        }
                    )
                }
            )
        }

        // Écran 2: Camera (capture photo)
        composable(route = NavRoutes.CAMERA) {
            CameraScreen(
                // Callback après reconnaissance de texte
                onTextRecognized = { recognizedText ->
                    // Navigate vers ResultScreen avec le texte reconnu
                    // On encode le texte pour gérer les caractères spéciaux
                    val encodedText = java.net.URLEncoder.encode(
                        recognizedText,
                        "UTF-8"
                    )
                    navController.navigate(NavRoutes.resultWithText(encodedText))
                },
                // Callback pour retour arrière
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Écran 3: Result (affichage du texte)
        composable(
            route = NavRoutes.RESULT,
            // Définition du paramètre "recognizedText"
            arguments = listOf(
                navArgument("recognizedText") {
                    type = NavType.StringType  // Type = String
                    defaultValue = ""          // Valeur par défaut
                }
            )
        ) { backStackEntry ->
            // Récupération du paramètre depuis la route
            val encodedText = backStackEntry.arguments?.getString("recognizedText") ?: ""
            // Décodage du texte
            val recognizedText = java.net.URLDecoder.decode(encodedText, "UTF-8")

            ResultScreen(
                recognizedText = recognizedText,
                onBack = {
                    // Retour à l'écran Home (efface tout l'historique)
                    navController.popBackStack(
                        NavRoutes.HOME,
                        inclusive = false
                    )
                },
                onScanAgain = {
                    // Retour à l'écran Camera
                    navController.popBackStack()
                }
            )
        }
    }
}