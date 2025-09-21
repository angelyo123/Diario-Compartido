package com.diariocompartido

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.diariocompartido.databinding.FragmentAddEntryBinding
import com.diariocompartido.domain.model.Entry
import com.diariocompartido.ui.home.adapter.HomeViewModel
import java.util.*

class AddEntryFragment : Fragment() {

    private var _binding: FragmentAddEntryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddEntryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSave.setOnClickListener {
            val text = binding.etEntry.text.toString()
            val mood = when (binding.chipGroup.checkedChipId) {
                binding.chipHappy.id -> "Feliz"
                binding.chipSad.id -> "Triste"
                else -> "Neutral"
            }

            if (text.isBlank()) {
                Toast.makeText(requireContext(), "Escribe algo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 🔑 Recuperar el nombre desde SharedPreferences
            val prefs = requireContext().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
            val userName = prefs.getString("user_name", "Anon") ?: "Anon"

            val entry = Entry(
                id = UUID.randomUUID().toString(),
                author = userName, // 👈 usa el nombre real del usuario
                text = text,
                mood = mood,
                createAt = System.currentTimeMillis()
            )

            viewModel.addEntry(entry)
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}