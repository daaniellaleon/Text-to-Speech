// Integrantes: Danna Dawkins y Daniella De Leon

package com.example.ttsapp

import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextToSpeechScreen() {
    var textToSpeak by remember { mutableStateOf("Hola! Bienvenido a Text To Speech.") }
    var availableVoices by remember { mutableStateOf<List<Voice>>(emptyList()) }
    var selectedVoice by remember { mutableStateOf<Voice?>(null) }
    var dropdownExpanded by remember { mutableStateOf(false) }

    val tts = rememberTextToSpeech { voices ->
        availableVoices = voices
        selectedVoice = voices.firstOrNull()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Integrantes: Danna Dawkins y Daniella De Leon",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Textarea multilinea con wrap
        OutlinedTextField(
            value = textToSpeak,
            onValueChange = { textToSpeak = it },
            label = { Text("Escribe el texto a reproducir") },
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            maxLines = 8,
            minLines = 4
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Selector de voces
        if (availableVoices.isNotEmpty()) {
            ExposedDropdownMenuBox(
                expanded = dropdownExpanded,
                onExpandedChange = { dropdownExpanded = !dropdownExpanded },
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = selectedVoice?.name ?: "Selecciona una voz",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Voz") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = dropdownExpanded,
                    onDismissRequest = { dropdownExpanded = false }
                ) {
                    availableVoices.forEach { voice ->
                        DropdownMenuItem(
                            text = { Text(voice.name) },
                            onClick = {
                                selectedVoice = voice
                                dropdownExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }

        // Botón reproducir
        Button(
            onClick = {
                selectedVoice?.let { tts?.voice = it }
                tts?.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, null)
            },
            enabled = tts != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("▶  Reproducir")
        }
    }
}
