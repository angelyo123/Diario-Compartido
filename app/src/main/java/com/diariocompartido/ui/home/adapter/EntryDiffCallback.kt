package com.diariocompartido.ui.home.adapter

import androidx.recyclerview.widget.DiffUtil
import com.diariocompartido.domain.model.Entry

object EntryDiffCallback : DiffUtil.ItemCallback<Entry>() {
    override fun areItemsTheSame(oldItem: Entry, newItem: Entry): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Entry, newItem: Entry): Boolean {
        // 👇 compara solo lo visible en la UI
        return oldItem.text == newItem.text &&
                oldItem.mood == newItem.mood &&
                oldItem.author == newItem.author &&
                oldItem.createAt == newItem.createAt &&
                oldItem.commentsCount == newItem.commentsCount &&
                oldItem.likes.size == newItem.likes.size // ⚡ solo el número, no la lista entera
    }
}
