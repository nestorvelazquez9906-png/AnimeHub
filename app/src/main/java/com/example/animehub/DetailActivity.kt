package com.example.animehub

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class DetailActivity : AppCompatActivity() {

    private lateinit var anime: Anime

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        anime = intent.getSerializableExtra("anime") as Anime

        setupViews()
        setupListeners()
    }

    private fun setupViews() {
        findViewById<TextView>(R.id.tvTitle).text = anime.title
        findViewById<TextView>(R.id.tvJapaneseTitle).text = anime.titleJapanese
        findViewById<TextView>(R.id.tvRating).text = String.format("%.1f", anime.rating)
        findViewById<TextView>(R.id.tvEpisodes).text = anime.episodes.toString()
        findViewById<TextView>(R.id.tvYear).text = anime.year.toString()
        findViewById<TextView>(R.id.tvType).text = anime.type
        findViewById<TextView>(R.id.tvStatus).text = anime.status
        findViewById<TextView>(R.id.tvStudio).text = anime.studio
        findViewById<TextView>(R.id.tvSynopsis).text = anime.description

        // Setup status color
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        when (anime.status.lowercase()) {
            "finalizado" -> tvStatus.setTextColor(getColor(R.color.success))
            "emisión" -> tvStatus.setTextColor(getColor(R.color.warning))
            else -> tvStatus.setTextColor(getColor(R.color.accent_orange))
        }

        // Setup favorite button icon
        val btnFavorite = findViewById<ImageButton>(R.id.btnFavorite)
        btnFavorite.setImageResource(
            if (anime.isFavorite) R.drawable.ic_favorite
            else R.drawable.ic_favorite_border
        )

        // Setup genres
        val chipGroup = findViewById<ChipGroup>(R.id.chipGroupGenres)
        anime.genres.forEach { genre ->
            val chip = Chip(this)
            chip.text = genre
            chip.isClickable = false
            chip.setChipBackgroundColorResource(android.R.color.transparent)
            chip.setTextColor(getColor(R.color.accent_orange))
            chip.chipStrokeColor = getColorStateList(R.color.accent_orange)
            chip.chipStrokeWidth = 1f
            chipGroup.addView(chip)
        }

        // Load cover image (placeholder for now)
        // Glide.with(this).load(anime.imageUrl).placeholder(R.drawable.ic_anime_placeholder).into(findViewById(R.id.ivCover))
    }

    private fun setupListeners() {
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<ImageButton>(R.id.btnFavorite).setOnClickListener {
            Toast.makeText(this, "${anime.title} ${if (anime.isFavorite) "removido de" else "agregado a"} favoritos", Toast.LENGTH_SHORT).show()
        }

        findViewById<ImageButton>(R.id.btnAddToList).setOnClickListener {
            Toast.makeText(this, "Agregar a lista", Toast.LENGTH_SHORT).show()
        }
    }
}