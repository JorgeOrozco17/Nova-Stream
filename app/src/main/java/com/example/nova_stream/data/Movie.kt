package com.example.nova_stream.data

data class Movie(
    val id: Int,
    val title: String,
    val description: String,
    val imageUrl: String, // URL de imagen vertical (poster)
    val backdropUrl: String // URL de imagen horizontal (fondo)
)

// Datos de prueba (Mock Data)
val movieList = listOf(
    Movie(
        1,
        "Interstellar",
        "Un equipo de exploradores viaja a través de un agujero de gusano en el espacio en un intento de asegurar la supervivencia de la humanidad.",
        "https://image.tmdb.org/t/p/w500/gEU2QniL6E8ahDaX06eUrqXl0Tx.jpg",
        "https://image.tmdb.org/t/p/original/rAiYTfKGqDCRIIqo664sY9XZIVQ.jpg"
    ),
    Movie(
        2,
        "Dune",
        "Paul Atreides, un joven brillante y talentoso nacido con un gran destino más allá de su comprensión, debe viajar al planeta más peligroso del universo.",
        "https://image.tmdb.org/t/p/w500/d5NXSklXo0qyIYkgV94XAgMIckC.jpg",
        "https://image.tmdb.org/t/p/original/jYLh4LOTK2a7Qe9tD38Nn658y1O.jpg"
    ),
    Movie(
        3,
        "Inception",
        "Un ladrón que roba secretos corporativos a través del uso de la tecnología de compartir sueños se le da la tarea inversa de plantar una idea en la mente de un C.E.O.",
        "https://image.tmdb.org/t/p/w500/9gk7admal4zl52gG4W0IZZN12nXi.jpg",
        "https://image.tmdb.org/t/p/original/s3TBrRGB1jav7y4argnzGbWJuh8.jpg"
    ),
    // Puedes repetir estos datos para llenar la lista
    Movie(4, "The Matrix", "Un hacker aprende la verdad.", "https://image.tmdb.org/t/p/w500/f89U3ADr1oiB1s9GkdPOEpXUk5H.jpg", "https://image.tmdb.org/t/p/original/l4QHerTSbMI7qgvxYnMBxJMmB7k.jpg"),
    Movie(5, "Avengers", "Héroes unidos.", "https://image.tmdb.org/t/p/w500/RYMX2wcKCBAr24UyPD7xwmjaTn.jpg", "https://image.tmdb.org/t/p/original/nNmJRkg8wWnRmzQDe2FwKbPIsJV.jpg")
)