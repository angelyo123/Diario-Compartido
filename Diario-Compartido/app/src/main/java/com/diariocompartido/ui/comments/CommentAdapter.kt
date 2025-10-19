package com.diariocompartido.ui.comments

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.diariocompartido.R
import com.diariocompartido.domain.model.Comment
import com.diariocompartido.util.applyBubbleStyle
import com.diariocompartido.util.setAuthorComment

class CommentAdapter :
    ListAdapter<Comment, CommentAdapter.CommentVH>(CommentDiffCallback) {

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


    override fun onBindViewHolder(holder: CommentVH, position: Int) {



        val item = getItem(position)

        val prefs = holder.itemView.context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        val currentUser = prefs.getString("user_name", "Anon")

        Log.d("CommentAdapter", "authorId=${item.authorId}, text=${item.text}")

        holder.tvFull.setAuthorComment(item.authorId, item.text)
        holder.container.applyBubbleStyle(item.authorId == currentUser)

        holder.btnLike.setOnClickListener {
            // futuro: manejar like de comentario
        }

        holder.btnReply.setOnClickListener {
            // futuro: manejar reply
        }
    }
}
