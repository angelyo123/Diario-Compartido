package com.diariocompartido.ui.comments

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.ViewCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.diariocompartido.databinding.FragmentCommentBinding
import com.diariocompartido.ui.comments.CommentAdapter
import com.diariocompartido.ui.home.adapter.HomeViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import androidx.core.view.WindowInsetsCompat

class CommentFragment : Fragment() {

    private var _binding: FragmentCommentBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by activityViewModels()
    private val args: CommentFragmentArgs by navArgs()

    private lateinit var adapter: CommentAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCommentBinding.inflate(inflater, container, false)
        return binding.root

    }



    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ViewCompat.setOnApplyWindowInsetsListener(binding.commentBox) { v, insets ->
            val imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime()) // teclado
            val navBarInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars()) // barra sistema

            val params = v.layoutParams as ViewGroup.MarginLayoutParams
            params.bottomMargin = maxOf(imeInsets.bottom, navBarInsets.bottom)
            v.layoutParams = params

            insets
        }
        val entryId = args.entryId

        adapter = CommentAdapter()
        binding.rvComments.layoutManager = LinearLayoutManager(requireContext()) // 👈 Faltaba esto
        binding.rvComments.adapter = adapter

        binding.rvComments.adapter = adapter

        // Escucha cambios en comentarios
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.getCommentsFlow(args.entryId).collectLatest { comments ->
                adapter.submitList(comments)

                if (comments.isNotEmpty()) {
                    binding.rvComments.post {
                        binding.rvComments.smoothScrollToPosition(comments.size - 1)
                    }
                }
            }
        }

        binding.btnSend.setOnClickListener {
            val text = binding.etComment.text.toString().trim()
            if (text.isEmpty()) return@setOnClickListener

            val prefs = requireContext().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
            val userName = prefs.getString("user_name", "Anon") ?: "Anon"

            viewModel.addComment(args.entryId, userName, text)
            binding.etComment.text.clear()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}