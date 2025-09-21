package com.diariocompartido.ui.home.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.diariocompartido.R
import com.diariocompartido.domain.model.Entry
import java.text.SimpleDateFormat
import java.util.*
class EntryAdapter(
    private var items: List<Entry>
): RecyclerView.Adapter<EntryAdapter.EntryVH>(){
    class EntryVH(itemView: View): RecyclerView.ViewHolder(itemView){
        val tvAuthorAndDate: TextView= itemView.findViewById(R.id.tvAuthorAndDate)
        val tvText: TextView = itemView.findViewById(R.id.tvText)
        val tvMood: TextView = itemView.findViewById(R.id.tvMood)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntryVH {
        val v= LayoutInflater.from(parent.context)
            .inflate(R.layout.item_entry, parent, false)
        return EntryVH(v)
    }

    override fun getItemCount(): Int= items.size

    override fun onBindViewHolder(holder: EntryVH, position: Int) {
        val item = items[position]
        holder.tvText.text = item.text

        val date = Date(item.createAt)
        val fmt = SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault())
        holder.tvAuthorAndDate.text = "${item.author} • ${fmt.format(date)}"

        holder.tvMood.text = item.mood?.let { "Estado: $it" } ?: ""
    }

    fun submitList(newItems: List<Entry>) {
        items = newItems
        notifyDataSetChanged() // luego: reemplazar por DiffUtil
    }
}