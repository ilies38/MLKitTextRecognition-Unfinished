package com.example.mlkittextrecognition.ml

import android.content.Context
import android.net.Uri

/**
 * TextAnalyzer - Utility class to analyze text with ML Kit
 *
 * Uses Google ML Kit Text Recognition (on-device)
 * Works offline, no internet needed!
 *
 * TODO: Complete this class to make text recognition work
 *
 * Process:
 * 1. Convert Uri to InputImage (ML Kit format)
 * 2. Pass image to TextRecognizer
 * 3. Extract detected text
 * 4. Return result via callbacks
 */
object TextAnalyzer {

    /**
     * analyzeImage - Analyze an image and extract text
     *
     * @param context Android Context
     * @param imageUri Uri of the image to analyze
     * @param onSuccess Callback with recognized text
     * @param onFailure Callback in case of error
     *
     * TODO: Complete this function
     */
    fun analyzeImage(
        context: Context,
        imageUri: Uri,
        onSuccess: (String) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        try {
            // ══════════════════════════════════════════════════════════
            // TODO 1: CREATE INPUT IMAGE
            // ══════════════════════════════════════════════════════════

            // TODO: Create InputImage from imageUri
            // Hint: Use InputImage.fromFilePath(context, imageUri)
            // You'll need to import: com.google.mlkit.vision.common.InputImage

            TODO("Step 1: Create InputImage from imageUri")

            // ══════════════════════════════════════════════════════════
            // TODO 2: CREATE TEXT RECOGNIZER
            // ══════════════════════════════════════════════════════════

            // TODO: Create TextRecognizer instance
            // Hint: Use TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
            // You'll need to import:
            // - com.google.mlkit.vision.text.TextRecognition
            // - com.google.mlkit.vision.text.latin.TextRecognizerOptions

            TODO("Step 2: Create TextRecognizer instance")

            // ══════════════════════════════════════════════════════════
            // TODO 3: PROCESS IMAGE
            // ══════════════════════════════════════════════════════════

            // TODO: Process the image with recognizer
            // Hint: Use recognizer.process(image)
            //       .addOnSuccessListener { visionText ->
            //           val detectedText = visionText.text
            //           onSuccess(detectedText)
            //           recognizer.close()
            //       }
            //       .addOnFailureListener { exception ->
            //           onFailure(exception)
            //           recognizer.close()
            //       }

            TODO("Step 3: Process image with ML Kit and return results")

        } catch (e: Exception) {
            // Error during InputImage creation
            onFailure(e)
        }
    }
}