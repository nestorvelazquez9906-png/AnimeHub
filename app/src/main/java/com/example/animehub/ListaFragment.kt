package com.example.animehub

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.animehub.databinding.FragmentListaBinding

class ListaFragment : Fragment() {

    private var _binding: FragmentListaBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: AnimeAdapter
    private val allAnimes = mutableListOf<Anime>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadSampleData()
        setupFilters()
    }

    private fun setupRecyclerView() {
        adapter = AnimeAdapter(emptyList()) {  anime->
            // Navegar a detalles
            val bundle = Bundle().apply { putSerializable("anime", anime ) }
            // findNavController().navigate(R.id.action_to_detail, bundle)
        }
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@ListaFragment.adapter
        }
    }

    private fun putSerializable(key: String, value: Anime) {}

    private fun loadSampleData() {
        allAnimes.addAll(listOf(
            Anime(1, "Frieren: Beyond Journey's End", "Sousou no Frieren",
                "Después de derrotar al Rey Demonio...", 9.3, 2023, 28, "TV",
                "Finalizado", listOf("Aventura", "Drama", "Fantasía"), "Madhouse"),
            Anime(2, "Attack on Titan", "Shingeki no Kyojin",
                "Batallas épicas...", 9.1, 2013, 88, "TV",
                "Finalizado", listOf("Acción", "Drama", "Fantasía"), "WIT Studio"),
            Anime(3, "Jujutsu Kaisen", "",
                "Hechiceros modernos...", 8.8, 2020, 24, "TV",
                "Finalizado", listOf("Acción", "Sobrenatural"), "MAPPA"),
            Anime(4, "Demon Slayer", "Kimetsu no Yaiba",
                "Cazadores de demonios...", 8.7, 2019, 26, "TV",
                "Finalizado", listOf("Acción", "Aventura", "Fantasía"), "Ufotable"),
            Anime(5, "One Piece", "",
                "La legendaria travesía...", 9.0, 1999, 1000, "TV",
                "Emisión", listOf("Acción", "Aventura", "Comedia"), "Toei Animation")
        ))
        adapter.updateList(allAnimes)
        binding.tvResultCount.text = "${allAnimes.size} de ${allAnimes.size} animes"
    }

    private fun setupFilters() {
        binding.chipAllGenres.setOnClickListener {
            adapter.updateList(allAnimes)
            binding.tvResultCount.text = "${allAnimes.size} de ${allAnimes.size} animes"
        }
        binding.chipAction.setOnClickListener {
            val filtered = allAnimes.filter { it.genres.contains("Acción") }
            adapter.updateList(filtered)
            binding.tvResultCount.text = "${filtered.size} de ${allAnimes.size} animes"
        }
        // Agregar más filtros...
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}