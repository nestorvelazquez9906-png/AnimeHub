package com.example.animehub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.animehub.databinding.FragmentFavoritosBinding

class FavoritosFragment : Fragment() {

    private var _binding: FragmentFavoritosBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AnimeAdapter
    private val favoriteAnimes = mutableListOf<Anime>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritosBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadFavorites()
    }

    private fun setupRecyclerView() {
        adapter = AnimeAdapter(emptyList()) { anime ->
            val intent = Intent(requireContext(), DetailActivity::class.java)
            intent.putExtra("anime", anime)
            startActivity(intent)
        }
        binding.recyclerViewFavorites.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@FavoritosFragment.adapter
        }
    }

    private fun loadFavorites() {

        if (favoriteAnimes.isEmpty()) {
            binding.emptyState.visibility = View.VISIBLE
            binding.recyclerViewFavorites.visibility = View.GONE
        } else {
            binding.emptyState.visibility = View.GONE
            binding.recyclerViewFavorites.visibility = View.VISIBLE
            adapter.updateList(favoriteAnimes)
            binding.tvCount.text = "${favoriteAnimes.size} anime"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}