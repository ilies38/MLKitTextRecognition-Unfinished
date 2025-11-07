package com.example.mlkittextrecognition.ml

import android.content.Context
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

/**
 * TextAnalyzer - Classe utilitaire pour analyser du texte avec ML Kit
 *
 * Utilise Google ML Kit Text Recognition (on-device)
 * Fonctionne hors ligne, pas besoin d'internet !
 *
 * Process:
 * 1. Convertit l'Uri en InputImage (format ML Kit)
 * 2. Passe l'image au TextRecognizer
 * 3. Extrait le texte détecté
 * 4. Retourne le résultat via callbacks
 */
object TextAnalyzer {

    /**
     * analyzeImage - Analyse une image et extrait le texte
     *
     * @param context Context Android
     * @param imageUri Uri de l'image à analyser
     * @param onSuccess Callback avec le texte reconnu
     * @param onFailure Callback en cas d'erreur
     */
    fun analyzeImage(
        context: Context,
        imageUri: Uri,
        onSuccess: (String) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        try {
            // ══════════════════════════════════════════════════════════
            // 1️⃣ CRÉATION DE L'INPUT IMAGE
            // ══════════════════════════════════════════════════════════

            // InputImage = format requis par ML Kit
            // Plusieurs façons de créer:
            // - fromFilePath (depuis un fichier)
            // - fromBitmap (depuis un Bitmap)
            // - fromByteArray (depuis bytes)
            // - fromMediaImage (depuis Camera2)

            val image = InputImage.fromFilePath(context, imageUri)

            // ══════════════════════════════════════════════════════════
            // 2️⃣ CRÉATION DU TEXT RECOGNIZER
            // ══════════════════════════════════════════════════════════

            // TextRecognizerOptions = configuration du recognizer
            // .DEFAULT_OPTIONS = paramètres par défaut (Latin, anglais, français, etc.)
            // Autres options possibles:
            // - ChineseTextRecognizerOptions pour le chinois
            // - DevanagariTextRecognizerOptions pour l'hindi
            // - JapaneseTextRecognizerOptions pour le japonais
            // - KoreanTextRecognizerOptions pour le coréen

            val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

            // ══════════════════════════════════════════════════════════
            // 3️⃣ TRAITEMENT DE L'IMAGE
            // ══════════════════════════════════════════════════════════

            // process() = méthode asynchrone qui analyse l'image
            // Retourne un Task<Text> (API Google Tasks)

            recognizer.process(image)
                .addOnSuccessListener { visionText ->
                    // ✅ Succès de la reconnaissance

                    // visionText.text = tout le texte détecté concaténé
                    val detectedText = visionText.text

                    // Optionnel: On peut aussi accéder aux blocs, lignes, éléments
                    // pour une analyse plus fine:
                    // visionText.textBlocks → List<TextBlock>
                    // block.lines → List<Line>
                    // line.elements → List<Element>

                    // Exemple d'analyse détaillée (commenté car pas utilisé ici):
                    /*
                    for (block in visionText.textBlocks) {
                        val blockText = block.text
                        val blockCornerPoints = block.cornerPoints  // Position du bloc
                        val blockFrame = block.boundingBox          // Rectangle englobant

                        for (line in block.lines) {
                            val lineText = line.text
                            val lineCornerPoints = line.cornerPoints

                            for (element in line.elements) {
                                val elementText = element.text
                                // element = mot individuel
                            }
                        }
                    }
                    */

                    // Callback avec le texte détecté
                    onSuccess(detectedText)

                    // Fermeture du recognizer (libère les ressources)
                    recognizer.close()
                }
                .addOnFailureListener { exception ->
                    // ❌ Échec de la reconnaissance
                    onFailure(exception)
                    recognizer.close()
                }

        } catch (e: Exception) {
            // ❌ Erreur lors de la création de l'InputImage
            onFailure(e)
        }
    }

    /**
     * analyzeImageDetailed - Version avancée avec accès aux blocs de texte
     * (Optionnel, non utilisé dans le projet de base)
     *
     * Retourne une structure détaillée avec:
     * - Texte complet
     * - Blocs de texte
     * - Positions (bounding boxes)
     * - Confiance de détection
     */
    fun analyzeImageDetailed(
        context: Context,
        imageUri: Uri,
        onSuccess: (TextResult) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        try {
            val image = InputImage.fromFilePath(context, imageUri)
            val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

            recognizer.process(image)
                .addOnSuccessListener { visionText ->
                    // Construction d'un objet résultat structuré
                    val result = TextResult(
                        fullText = visionText.text,
                        blockCount = visionText.textBlocks.size,
                        blocks = visionText.textBlocks.map { block ->
                            TextBlock(
                                text = block.text,
                                confidence = 0f,  // ML Kit ne fournit pas confidence par défaut
                                boundingBox = block.boundingBox
                            )
                        }
                    )

                    onSuccess(result)
                    recognizer.close()
                }
                .addOnFailureListener { exception ->
                    onFailure(exception)
                    recognizer.close()
                }
        } catch (e: Exception) {
            onFailure(e)
        }
    }
}

/**
 * Data classes pour la version détaillée (optionnel)
 */
data class TextResult(
    val fullText: String,
    val blockCount: Int,
    val blocks: List<TextBlock>
)

data class TextBlock(
    val text: String,
    val confidence: Float,
    val boundingBox: android.graphics.Rect?
)