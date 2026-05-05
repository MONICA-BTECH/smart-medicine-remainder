package com.example.smarthealthassistant

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.provider.MediaStore
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

class PrescriptionScanner {

    fun scanFromUri(
        context: Context,
        uri: Uri,
        onResult: (String) -> Unit
    ) {
        val bitmap: Bitmap =
            MediaStore.Images.Media.getBitmap(context.contentResolver, uri)

        val image = InputImage.fromBitmap(bitmap, 0)

        val recognizer =
            TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

        recognizer.process(image)
            .addOnSuccessListener { visionText ->
                onResult(visionText.text)
            }
    }
}