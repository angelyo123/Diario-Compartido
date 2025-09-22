package com.diariocompartido.ui.home.adapter

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.diariocompartido.databinding.FragmentHomeBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import androidx.navigation.fragment.findNavController
import com.diariocompartido.R
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.core.view.WindowInsetsCompat
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private var lastListSize = 0 //variable de estado
    private val viewModel: HomeViewModel by activityViewModels()
    private val adapter = EntryAdapter(
        onLikeClick = { entryId ->
            val prefs = requireContext().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
            val userName = prefs.getString("user_name", "Anon") ?: "Anon"
            viewModel.toggleLike(entryId, userName)
        },
        onCommentClick = { entryId ->
            val action = HomeFragmentDirections.actionHomeFragmentToCommentFragment(entryId)
            findNavController().navigate(action)
        }
    )



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        binding.rVentries.layoutManager = LinearLayoutManager(requireContext())
        binding.rVentries.adapter = adapter

        view.findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            findNavController().navigate(R.id.action_HomeFragment_to_AddEntryFragment)
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.entries.collectLatest { list ->
                adapter.submitList(list)

                // 👇 solo hace scroll si hay un nuevo post
                if (list.size > lastListSize) {
                    binding.rVentries.post {
                        binding.rVentries.smoothScrollToPosition(0)
                    }
                }

                lastListSize = list.size
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.fabAdd) { view, insets ->
            val navBarInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val params = view.layoutParams as ViewGroup.MarginLayoutParams
            params.bottomMargin = params.bottomMargin + navBarInsets.bottom
            view.layoutParams = params
            insets
        }



    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}