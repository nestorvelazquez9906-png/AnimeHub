package com.example.animehub

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.animehub.databinding.AnimeItemBinding

class AnimeAdapter(
    private var animes: List<Anime>,
    private val onItemClick: (Anime) -> Unit
) : RecyclerView.Adapter<AnimeAdapter.AnimeViewHolder>() {

    class AnimeViewHolder(val binding: AnimeItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimeViewHolder {
        val binding = AnimeItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AnimeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AnimeViewHolder, position: Int) {
        val anime = animes[position]
        holder.binding.apply {
            animeTitle.text = anime.title
            tvYear.text = anime.year.toString()
            tvRating.text = String.format("%.1f", anime.rating)
            tvGenres.text = anime.genres.joinToString(" | ")
            tvStatus.text = anime.status

            // Color del estado
            when (anime.status.lowercase()) {
                "finalizado" -> tvStatus.setTextColor(holder.itemView.context.getColor(R.color.success))
                "emisión" -> tvStatus.setTextColor(holder.itemView.context.getColor(R.color.warning))
                else -> tvStatus.setTextColor(holder.itemView.context.getColor(R.color.accent_orange))
            }

            root.setOnClickListener { onItemClick(anime) }
            btnDetails.setOnClickListener { onItemClick(anime) }
        }
    }

    override fun getItemCount(): Int = animes.size

    fun updateList(newList: List<Anime>) {
        animes = newList
        notifyDataSetChanged()
    }
}