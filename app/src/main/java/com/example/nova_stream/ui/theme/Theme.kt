package com.example.nova_stream.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
import androidx.tv.material3.Typography

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun NovaStreamTheme(
    darkTheme: Boolean = true, // 🔥 Forzamos TV en oscuro
    content: @Composable () -> Unit,
) {
    val colorScheme = darkColorScheme(
        primary = Color(0xFFFFD700),       // Dorado elegante
        secondary = Color(0xFFFFE26F),
        background = Color.Black,
        surface = Color(0xFF111111),
        onSurface = Color.White
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(), // Puedes personalizarlo después
        content = content
    )
}
