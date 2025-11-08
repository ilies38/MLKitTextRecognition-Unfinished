# ML Kit Text Recognition - Unfinished Project

**Machine Learning on Mobile** - Exercise for Students

## Project Overview

This is an **incomplete Android application** that you need to complete by integrating **Google ML Kit** for text recognition.

### Your Mission

Complete the ML Kit integration to make text recognition work!

**What's provided:**
- Complete UI with Jetpack Compose
- Camera implementation with CameraX
- Navigation system
- Permission handling

**What you need to add:**
- ML Kit dependency
- Text recognition implementation

---

## Estimated Time

**30-45 minutes** for students familiar with Android development

---

## Getting Started

### Prerequisites

- **Android Studio** Iguana | 2023.2.1 or later
- **Minimum SDK**: 26 (Android 8.0)
- **Kotlin**: 1.9.22
- Basic knowledge of Kotlin and Android

### Setup

1. **Clone this repository:**
   ```bash
   git clone https://github.com/ilies38/MLKitTextRecognition-Unfinished.git
   cd MLKitTextRecognition-Unfinished
   ```

2. **Open in Android Studio:**
   - File → Open → Select the project folder

3. **Complete the TODOs** (see Tasks section below)

4. **Build and Run:**
   - Click Run button
   - Test your implementation!

---

## Tasks to Complete

### Task 1: Add ML Kit Dependency

**File:** `app/build.gradle.kts`

**Find this line:**
```kotlin
// TODO: Add ML Kit Text Recognition dependency here
```

**Replace with:**
```kotlin
implementation("com.google.mlkit:text-recognition:16.0.0")
```

**Then:** Sync Gradle files

---

### Task 2: Complete TextAnalyzer.kt

**File:** `app/src/main/java/com/example/mlkittextrecognition/ml/TextAnalyzer.kt`

You'll find 3 `TODO()` comments marking what needs to be completed.

#### TODO 1: Create InputImage
```kotlin
// Replace TODO("Step 1: Create InputImage from imageUri")
val image = InputImage.fromFilePath(context, imageUri)
```

#### TODO 2: Create TextRecognizer
```kotlin
// Replace TODO("Step 2: Create TextRecognizer instance")
val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
```

#### TODO 3: Process Image
```kotlin
// Replace TODO("Step 3: Process image with ML Kit and return results")
recognizer.process(image)
    .addOnSuccessListener { visionText ->
        val detectedText = visionText.text
        onSuccess(detectedText)
        recognizer.close()
    }
    .addOnFailureListener { exception ->
        onFailure(exception)
        recognizer.close()
    }
```

#### Add Required Imports
```kotlin
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
```

---

### Task 3: Test Your Implementation

1. **Build → Rebuild Project**
2. **Run the app**
3. **Test with:**
   - Load Image (works on emulator)
   - Camera Capture (works on physical device)

---

## Testing Guide

### On Emulator

1. Find an image with text on your computer
2. Drag & drop it into the emulator
3. Open the app
4. Click "Load Image"
5. Select the uploaded image
6. Text should be recognized!

### On Physical Device

1. Open the app
2. Click "Open Camera"
3. Allow camera permission
4. Point at text (book, poster, screen)
5. Take photo
6. Text should be recognized!

---

## Learning Resources

### Official Documentation

- [ML Kit Text Recognition](https://developers.google.com/ml-kit/vision/text-recognition/android)
- [CameraX Overview](https://developer.android.com/training/camerax)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)

### Key Concepts

**ML Kit Process Flow:**
```
Image → InputImage → TextRecognizer → Text → String
```

**Key Classes:**
- `InputImage` - ML Kit input format
- `TextRecognition` - Entry point
- `TextRecognizer` - Performs recognition
- `Text` - Recognition result

---

## Common Issues

### "Unresolved reference: InputImage"

**Solution:** Add import and ML Kit dependency
```kotlin
import com.google.mlkit.vision.common.InputImage
```

### "No text detected"

**Causes:**
- Blurry image
- Poor lighting
- Text too small

**Solutions:**
- Use clear, high-contrast images
- Ensure good lighting
- Text should be horizontal

---

## Bonus Challenges

### Challenge 1: Multi-Language Support
Add support for other languages (Chinese, Japanese, etc.)

### Challenge 2: Block Detection
Extract text blocks with bounding boxes

### Challenge 3: Confidence Scores
Display recognition confidence for each block

---

## Completion Checklist

- [ ] Added ML Kit dependency
- [ ] Completed all TODOs in TextAnalyzer.kt
- [ ] Added required imports
- [ ] App builds without errors
- [ ] Can load image from gallery
- [ ] Text recognition works
- [ ] Copy button works

---

## Need Help?

1. Check [TASKS.md](TASKS.md) for detailed instructions
2. Review official ML Kit documentation
3. Ask your instructor or teammates

---

## Course Information

**Course:** Machine Learning on Mobile  
**Project:** ML Kit Text Recognition  
**Authors:** ilies38 & Partner  
**Date:** November 2025

---

## Files Structure

```
MLKitTextRecognition-Unfinished/
├── app/
│   ├── src/main/java/.../
│   │   ├── MainActivity.kt
│   │   ├── screens/
│   │   │   ├── HomeScreen.kt
│   │   │   ├── CameraScreen.kt
│   │   │   └── ResultScreen.kt
│   │   ├── nav/
│   │   │   └── AppNav.kt
│   │   └── ml/
│   │       └── TextAnalyzer.kt  (Complete this!)
│   └── build.gradle.kts         (Add dependency here!)
├── build.gradle.kts
├── settings.gradle.kts
├── README.md
└── TASKS.md
```

---

## Good Luck!

Once completed, you'll have successfully integrated ML Kit into an Android app!

**Repository:** https://github.com/ilies38/MLKitTextRecognition-Unfinished

---

Made with care for Machine Learning on Mobile course
