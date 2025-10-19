package com.diariocompartido.ui.onboarding

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.diariocompartido.MainActivity
import com.diariocompartido.R

class OnboardingFragment: Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_onboarding, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val inputName = view.findViewById<EditText>(R.id.inputName)
        val btnContinue = view.findViewById<Button>(R.id.btnContinue)

        btnContinue.setOnClickListener {
            val name = inputName.text.toString().trim()
            if (name.isEmpty()) {
                inputName.error = "Por favor ingresa tu nombre"
                return@setOnClickListener
            }
            // Guarda el nombre
            requireContext()
                .getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
                .edit()
                .putString("user_name", name)
                .apply()

            // Navega al Home dentro del mismo NavHost
            findNavController().navigate(R.id.action_OnboardingFragment_to_HomeFragment)
        }
    }
}