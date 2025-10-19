package com.diariocompartido.domain.model
import com.google.firebase.firestore.IgnoreExtraProperties

@IgnoreExtraProperties
data class Comment (

    val id: String = "",
    val authorId: String = "",
    val text: String = "",
    val createdAt: Long = 0L
)