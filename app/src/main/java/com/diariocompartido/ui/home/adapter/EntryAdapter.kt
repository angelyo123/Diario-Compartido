package com.diariocompartido.ui.home.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.diariocompartido.R
import com.diariocompartido.domain.model.Entry
import java.text.SimpleDateFormat
import java.util.*
class EntryAdapter(
    private val onLikeClick: (String) -> Unit,
    private val onCommentClick: (String) -> Unit
) : ListAdapter<Entry, EntryAdapter.EntryVH>(EntryDiffCallback) {

    class EntryVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvAuthorAndDate: TextView = itemView.findViewById(R.id.tvAuthorAndDate)
        val tvText: TextView = itemView.findViewById(R.id.tvText)
        val tvMood: TextView = itemView.findViewById(R.id.tvMood)
        val btnLike: Button = itemView.findViewById(R.id.btnLike)
        val btnComment: Button = itemView.findViewById(R.id.btnComment)
        val tvLikesCount: TextView = itemView.findViewById(R.id.tvLikesCount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntryVH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_entry, parent, false)
        return EntryVH(v)
    }

    override fun onBindViewHolder(holder: EntryVH, position: Int) {
        val item = getItem(position)

        holder.tvText.text = item.text

        val date = Date(item.createAt)
        val fmt = SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault())
        holder.tvAuthorAndDate.text = "${item.author} • ${fmt.format(date)}"

        holder.tvMood.text = item.mood?.let { "Estado: $it" } ?: ""

        holder.tvLikesCount.text = "${item.likes.size} likes"

        holder.btnLike.setOnClickListener {
            onLikeClick(item.id)

            //animación suave del like
            val anim = AnimationUtils.loadAnimation(holder.itemView.context, R.anim.like_bounce)
            holder.btnLike.startAnimation(anim)
        }

        holder.btnComment.setOnClickListener {
            onCommentClick(item.id)
        }

    }
}