package com.diariocompartido.ui.comments

import android.content.Context
import android.text.SpannableStringBuilder
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.text.bold
import androidx.recyclerview.widget.RecyclerView
import com.diariocompartido.R
import com.diariocompartido.util.applyBubbleStyle
import com.diariocompartido.util.setAuthorComment


class CommentAdapter(
    private var items: List<Map<String, Any>>
) : RecyclerView.Adapter<CommentAdapter.CommentVH>() {

    class CommentVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val container: LinearLayout = itemView.findViewById(R.id.commentContainer)
        val tvFull: TextView = itemView.findViewById(R.id.tvCommentFull)
        val btnLike: TextView = itemView.findViewById(R.id.btnLikeComment)
        val btnReply: TextView = itemView.findViewById(R.id.btnReplyComment)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommentVH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_comment, parent, false)
        return CommentVH(v)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: CommentVH, position: Int) {
        val item = items[position]
        val author = item["authorId"] as? String ?: "Anon"
        val text = item["text"] as? String ?: ""

        val prefs = holder.itemView.context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        val currentUser = prefs.getString("user_name", "Anon")

        holder.tvFull.setAuthorComment(author, text)
        holder.container.applyBubbleStyle(author == currentUser)

        holder.btnLike.setOnClickListener {
            // futuro: manejar like de comentario
        }

        holder.btnReply.setOnClickListener {
            // futuro: manejar reply
        }
    }

    fun submitList(newItems: List<Map<String, Any>>) {
        items = newItems
        notifyDataSetChanged()
    }
}