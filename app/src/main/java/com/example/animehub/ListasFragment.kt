package com.example.animehub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.animehub.databinding.FragmentListasBinding

class ListasFragment : Fragment() {

    private var _binding: FragmentListasBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentListasBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Show empty state for demo
        binding.emptyState.visibility = View.VISIBLE
        binding.recyclerViewLists.visibility = View.GONE

        binding.btnNewList.setOnClickListener {
            Toast.makeText(requireContext(), "Crear nueva lista", Toast.LENGTH_SHORT).show()
        }

        binding.btnCreateFirstList.setOnClickListener {
            Toast.makeText(requireContext(), "Crear primera lista", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}