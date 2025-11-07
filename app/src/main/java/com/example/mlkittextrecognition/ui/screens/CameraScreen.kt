package com.example.mlkittextrecognition.screens

import android.Manifest
import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.example.mlkittextrecognition.ml.TextAnalyzer
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import java.io.File
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.Executor

/**
 * CameraScreen - Écran de capture photo avec CameraX
 *
 * Fonctionnalités:
 * 1. Demande la permission CAMERA
 * 2. Affiche le preview de la caméra
 * 3. Capture une photo
 * 4. Analyse la photo avec ML Kit
 * 5. Renvoie le texte détecté
 *
 * @param onTextRecognized Callback avec le texte reconnu
 * @param onBack Callback pour retour arrière
 */
@OptIn(ExperimentalPermissionsApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CameraScreen(
    onTextRecognized: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    // ══════════════════════════════════════════════════════════
    // 🔐 GESTION DES PERMISSIONS
    // ══════════════════════════════════════════════════════════

    // État de la permission CAMERA
    val cameraPermissionState = rememberPermissionState(
        permission = Manifest.permission.CAMERA
    )

    // État de chargement (pendant l'analyse ML)
    var isAnalyzing by remember { mutableStateOf(false) }

    // Message d'erreur si problème
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // ══════════════════════════════════════════════════════════
    // 📸 CAMERAX SETUP
    // ══════════════════════════════════════════════════════════

    // ImageCapture = objet pour capturer des photos
    val imageCapture = remember { ImageCapture.Builder().build() }

    // Preview = affichage en temps réel de la caméra
    val preview = remember { Preview.Builder().build() }

    // Sélecteur de caméra (avant ou arrière)
    val cameraSelector = remember {
        CameraSelector.Builder()
            .requireLensFacing(CameraSelector.LENS_FACING_BACK)  // Caméra arrière
            .build()
    }

    // ══════════════════════════════════════════════════════════
    // 🎯 UI PRINCIPALE
    // ══════════════════════════════════════════════════════════

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Capture de texte") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Retour"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->

        // ══════════════════════════════════════════════════════════
        // 🔒 VÉRIFICATION PERMISSION
        // ══════════════════════════════════════════════════════════

        when {
            // Permission accordée → Afficher la caméra
            cameraPermissionState.status.isGranted -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    // Preview de la caméra
                    CameraPreview(
                        modifier = Modifier.fillMaxSize(),
                        preview = preview,
                        imageCapture = imageCapture,
                        cameraSelector = cameraSelector,
                        lifecycleOwner = lifecycleOwner
                    )

                    // Overlay avec le bouton de capture
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Message d'erreur si présent
                        errorMessage?.let { error ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.errorContainer
                                )
                            ) {
                                Text(
                                    text = error,
                                    modifier = Modifier.padding(16.dp),
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        }

                        // Indicateur de chargement
                        if (isAnalyzing) {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(16.dp))
                                    Text(
                                        text = "Analyse en cours...",
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                }
                            }
                        }

                        // Bouton de capture
                        FloatingActionButton(
                            onClick = {
                                // Capture et analyse de la photo
                                captureAndAnalyzeImage(
                                    context = context,
                                    imageCapture = imageCapture,
                                    onAnalyzing = { isAnalyzing = true },
                                    onSuccess = { recognizedText ->
                                        isAnalyzing = false
                                        if (recognizedText.isNotEmpty()) {
                                            onTextRecognized(recognizedText)
                                        } else {
                                            errorMessage = "Aucun texte détecté. Réessayez avec une image plus claire."
                                        }
                                    },
                                    onError = { error ->
                                        isAnalyzing = false
                                        errorMessage = error
                                    }
                                )
                            },
                            containerColor = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(72.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.PhotoCamera,
                                contentDescription = "Prendre une photo",
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
            }

            // Permission non demandée → Afficher un écran d'explication
            else -> {
                PermissionRequestScreen(
                    onRequestPermission = {
                        cameraPermissionState.launchPermissionRequest()
                    },
                    onBack = onBack,
                    paddingValues = paddingValues
                )
            }
        }
    }
}

/**
 * CameraPreview - Composable pour afficher le preview CameraX
 */
@Composable
fun CameraPreview(
    modifier: Modifier = Modifier,
    preview: Preview,
    imageCapture: ImageCapture,
    cameraSelector: CameraSelector,
    lifecycleOwner: androidx.lifecycle.LifecycleOwner
) {
    val context = LocalContext.current

    // AndroidView = intégration d'une View Android dans Compose
    AndroidView(
        factory = { ctx ->
            // Création du PreviewView (View native Android)
            PreviewView(ctx).apply {
                // Configuration de CameraX
                val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)

                cameraProviderFuture.addListener({
                    val cameraProvider = cameraProviderFuture.get()

                    // Connecte le preview à la surface
                    preview.setSurfaceProvider(surfaceProvider)

                    try {
                        // Détache toutes les caméras précédentes
                        cameraProvider.unbindAll()

                        // Attache la caméra au lifecycle avec preview et imageCapture
                        cameraProvider.bindToLifecycle(
                            lifecycleOwner,
                            cameraSelector,
                            preview,
                            imageCapture
                        )
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }, ContextCompat.getMainExecutor(ctx))
            }
        },
        modifier = modifier
    )
}

/**
 * PermissionRequestScreen - Écran demandant la permission caméra
 */
@Composable
fun PermissionRequestScreen(
    onRequestPermission: () -> Unit,
    onBack: () -> Unit,
    paddingValues: PaddingValues
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.PhotoCamera,
            contentDescription = null,
            modifier = Modifier.size(120.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Permission caméra requise",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Pour scanner du texte, l'application a besoin d'accéder à votre caméra.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onRequestPermission,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Autoriser la caméra")
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = onBack) {
            Text("Retour")
        }
    }
}

/**
 * captureAndAnalyzeImage - Capture une photo et l'analyse avec ML Kit
 */
private fun captureAndAnalyzeImage(
    context: Context,
    imageCapture: ImageCapture,
    onAnalyzing: () -> Unit,
    onSuccess: (recognizedText: String) -> Unit,
    onError: (errorMessage: String) -> Unit
) {
    // Création d'un fichier temporaire pour la photo
    val photoFile = File(
        context.cacheDir,
        SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US)
            .format(System.currentTimeMillis()) + ".jpg"
    )

    // Options de sortie pour ImageCapture
    val outputOptions = ImageCapture.OutputFileOptions.Builder(photoFile).build()

    // Executor pour les callbacks
    val executor = ContextCompat.getMainExecutor(context)

    // Capture de la photo
    imageCapture.takePicture(
        outputOptions,
        executor,
        object : ImageCapture.OnImageSavedCallback {
            override fun onImageSaved(outputFileResults: ImageCapture.OutputFileResults) {
                // Photo capturée avec succès
                onAnalyzing()

                // Analyse avec ML Kit
                val photoUri = Uri.fromFile(photoFile)
                TextAnalyzer.analyzeImage(
                    context = context,
                    imageUri = photoUri,
                    onSuccess = { recognizedText ->
                        onSuccess(recognizedText)
                        // Supprime le fichier temporaire
                        photoFile.delete()
                    },
                    onFailure = { exception ->
                        onError("Erreur d'analyse: ${exception.message}")
                        photoFile.delete()
                    }
                )
            }

            override fun onError(exception: ImageCaptureException) {
                onError("Erreur de capture: ${exception.message}")
            }
        }
    )
}