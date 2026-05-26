
package com.example.animehub

data class Anime(
    val id: Int,
    val title: String,
    val titleJapanese: String = "",
    val description: String,
    val rating: Double = 0.0,
    val year: Int = 2024,
    val episodes: Int = 0,
    val type: String = "TV",
    val status: String = "Finalizado", // Finalizado, Emisión, Próximamente
    val genres: List<String> = emptyList(),
    val studio: String = "",
    val isFavorite: Boolean = false,
    val imageUrl: String = ""
)