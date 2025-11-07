package com.example.mlkittextrecognition.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * HomeScreen - Application home screen
 *
 * Components:
 * - App title
 * - Description
 * - Button to launch camera
 * - Button to load image from gallery
 *
 * @param onNavigateToCamera Callback called when user clicks camera button
 * @param onLoadFromGallery Callback called when user selects an image
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToCamera: () -> Unit,
    onLoadFromGallery: (android.net.Uri) -> Unit = {}
) {
    // Launcher to select an image
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: android.net.Uri? ->
        uri?.let { onLoadFromGallery(it) }
    }

    // Scaffold = Material Design base structure
    // Contains: TopBar, BottomBar, FAB, Drawer, Content
    Scaffold(
        topBar = {
            // TopAppBar = app's top bar
            TopAppBar(
                title = {
                    Text(
                        text = "ML Kit Text Recognition",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        // Column = vertical layout of elements
        Column(
            // Modifier = component configuration
            modifier = Modifier
                .fillMaxSize()  // Fill all available space
                .padding(paddingValues)  // Respect Scaffold paddings
                .padding(24.dp),  // Inner padding

            // Vertical centering
            verticalArrangement = Arrangement.Center,
            // Horizontal centering
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ══════════════════════════════════════
            // 📱 MAIN ICON
            // ══════════════════════════════════════
            Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = "Camera Icon",
                modifier = Modifier.size(120.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(32.dp))

            // ══════════════════════════════════════
            // 📝 TITLE
            // ══════════════════════════════════════
            Text(
                text = "Text Recognition",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ══════════════════════════════════════
            // 📄 DESCRIPTION
            // ══════════════════════════════════════
            Text(
                text = "Use ML Kit to extract text from images.\n\n" +
                        "Take a photo or load an image containing text and let AI do the work!",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(48.dp))

            // ══════════════════════════════════════
            // 🎯 PRIMARY BUTTON - CAMERA
            // ══════════════════════════════════════
            Button(
                onClick = onNavigateToCamera,  // Call navigation callback
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                // Icon in button
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                // Button text
                Text(
                    text = "Open Camera",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ══════════════════════════════════════
            // 🖼️ SECONDARY BUTTON - GALLERY
            // ══════════════════════════════════════
            OutlinedButton(
                onClick = { imagePickerLauncher.launch("image/*") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Image,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Load Image",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ══════════════════════════════════════
            // ℹ️ ADDITIONAL INFO
            // ══════════════════════════════════════
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "💡 Tip",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "For best results, make sure the text is well-lit and sharp.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}