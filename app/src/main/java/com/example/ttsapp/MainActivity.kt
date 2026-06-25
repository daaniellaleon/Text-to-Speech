// Integrantes: Danna Dawkins y Daniella De Leon

package com.example.ttsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ttsapp.ui.theme.TTSAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TTSAppTheme {
                TextToSpeechScreen()
            }
        }
    }
}
