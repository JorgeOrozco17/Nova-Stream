package com.example.nova_stream

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import com.example.nova_stream.ui.screens.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Usamos MaterialTheme de TV
            MaterialTheme {
                // Surface asegura el fondo correcto y manejo de inputs básicos
                Surface(
                    shape = MaterialTheme.shapes.extraSmall
                ) {
                    HomeScreen()
                }
            }
        }
    }
}