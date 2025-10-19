package com.diariocompartido

import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.diariocompartido.databinding.FragmentAddEntryBinding
import com.diariocompartido.domain.model.Entry
import com.diariocompartido.ui.home.adapter.HomeViewModel
import kotlinx.coroutines.launch
import java.util.*
import com.bumptech.glide.Glide


class AddEntryFragment : Fragment() {

    private var _binding: FragmentAddEntryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by activityViewModels()

    private var selectedImageUri: Uri? = null

    // Launcher para galería
    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            selectedImageUri = uri
            // Mostrar preview
            Glide.with(this).load(uri).into(binding.ivPreview)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddEntryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSelectImage.setOnClickListener {
            pickImage.launch("image/*")
        }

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

            val prefs = requireContext().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
            val userName = prefs.getString("user_name", "Anon") ?: "Anon"

            val entry = Entry(
                id = UUID.randomUUID().toString(),
                author = userName,
                text = text,
                mood = mood,
                createAt = System.currentTimeMillis()
            )

            viewLifecycleOwner.lifecycleScope.launch {
                val result = viewModel.addEntryWithImage(entry, selectedImageUri).await()
                if (result.isSuccess) {
                    Toast.makeText(requireContext(), "Publicado con éxito", Toast.LENGTH_SHORT).show()
                    findNavController().navigateUp()
                } else {
                    Toast.makeText(requireContext(), "Error al publicar", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}