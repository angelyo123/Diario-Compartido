package com.diariocompartido.domain.model

import com.google.firebase.firestore.IgnoreExtraProperties

@IgnoreExtraProperties
data class Entry(
    val id: String = "",
    val author: String = "",
    val text: String = "",
    val mood: String? = null,
    val createAt: Long = 0L,
    val likes: List<String> = emptyList(),   // 👈 ids de usuarios que dieron like
    val commentsCount: Int = 0              // 👈 número de comentarios
)
