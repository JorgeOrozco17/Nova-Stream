package com.example.nova_stream.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.tv.material3.Button
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.nova_stream.data.Movie

@Composable
fun HeroSection(featuredMovie: Movie) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(400.dp)
    ) {
        // Imagen de fondo
        AsyncImage(
            model = featuredMovie.backdropUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Gradiente oscuro para que el texto se lea bien
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color.Black, Color.Transparent)
                    )
                )
        )

        // Texto y Botones
        Column(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 50.dp, bottom = 20.dp)
                .fillMaxWidth(0.5f) // Ocupa la mitad izquierda
        ) {
            Text(
                text = featuredMovie.title,
                style = MaterialTheme.typography.displayMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = featuredMovie.description,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.8f),
                maxLines = 3
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = { /* Acción de reproducir */ }) {
                Text("Reproducir")
            }
        }
    }
}

@Composable
fun MovieCategoryRow(title: String, movies: List<Movie>) {
    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            modifier = Modifier.padding(start = 32.dp, bottom = 8.dp)
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(movies) { movie ->
                TvMovieCard(movie = movie, onClick = { /* Navegar a detalle */ })
            }
        }
    }
}