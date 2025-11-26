package com.example.nova_stream.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.nova_stream.data.movieList
import com.example.nova_stream.ui.components.HeroSection
import com.example.nova_stream.ui.components.MovieCategoryRow
import com.example.nova_stream.ui.components.SidebarMenu

@Composable
fun HomeScreen() {
    // Layout Principal: Fila (Menú | Contenido)
    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // 1. Menú Lateral
        SidebarMenu(selectedItem = 0, onItemSelected = {})

        // 2. Contenido Scrolleable (Vertical)
        LazyColumn(
            modifier = Modifier.weight(1f) // Ocupa el resto del espacio
        ) {
            // A. Hero Section (Banner)
            item {
                HeroSection(featuredMovie = movieList.first())
            }

            // B. Carruseles de Películas
            item {
                MovieCategoryRow(title = "Tendencias", movies = movieList)
            }
            item {
                MovieCategoryRow(title = "Nuevos Lanzamientos", movies = movieList.shuffled())
            }
            item {
                MovieCategoryRow(title = "Acción y Aventura", movies = movieList)
            }
        }
    }
}