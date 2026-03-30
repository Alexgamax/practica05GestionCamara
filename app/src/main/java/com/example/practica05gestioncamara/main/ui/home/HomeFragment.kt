package com.example.practica05gestioncamara.main.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.practica05gestioncamara.databinding.FragmentHomeBinding
import com.example.practica05gestioncamara.main.activities.ProductListActivity
import com.example.practica05gestioncamara.main.activities.ScanActivity
import com.example.practica05gestioncamara.main.data.ProductRepository

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        val total = ProductRepository.getAll().size
        binding.tvProductosRegistrados.text = "Productos registrados: $total"

        binding.btnIrEscaner.setOnClickListener {
            startActivity(Intent(requireContext(), ScanActivity::class.java))
        }

        binding.btnIrLista.setOnClickListener {
            startActivity(Intent(requireContext(), ProductListActivity::class.java))
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onResume() {
        super.onResume()
        val total = ProductRepository.getAll().size
        binding.tvProductosRegistrados.text = "Productos registrados: $total"
    }
}