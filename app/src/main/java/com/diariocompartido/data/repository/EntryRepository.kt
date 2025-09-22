package com.diariocompartido.data.repository

import com.diariocompartido.domain.model.Entry
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import org.w3c.dom.Text

class EntryRepository {
    private val db = FirebaseFirestore.getInstance()

    suspend fun addEntry(entry: Entry): Result<Unit> {
        return try {
            db.collection("entries")
                .document(entry.id)   // 👈 usar el id generado en Kotlin
                .set(entry)
                .await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }


    fun getEntriesFlow(): Flow<List<Entry>> = callbackFlow {
        val subscription = db.collection("entries")
            .orderBy("createAt", com.google.firebase.firestore.Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents?.mapNotNull { it.toObject(Entry::class.java) } ?: emptyList()
                trySend(list)
            }
        awaitClose { subscription.remove() }
    }

    //funciones para manejar likes y comentarios

    suspend fun toggleLike(entryId: String, userId: String) {
        val entryRef = db.collection("entries").document(entryId)
        db.runTransaction { tx ->
            val snapshot = tx.get(entryRef)
            val currentLikes = snapshot.get("likes") as? List<String> ?: emptyList()
            val updatedLikes = if (currentLikes.contains(userId)) {
                currentLikes - userId
            } else {
                currentLikes + userId
            }
            tx.update(entryRef, "likes", updatedLikes)
        }.await()
    }

    suspend fun addComment(entryId: String, userId: String, text: String) {
        val commentsRef = db.collection("entries")
            .document(entryId)
            .collection("comments")

        val comment = mapOf(
            "authorId" to userId,
            "text" to text,
            "createdAt" to System.currentTimeMillis()
        )
        commentsRef.add(comment).await()

        // incrementar contador en la entrada
        val entryRef = db.collection("entries").document(entryId)
        entryRef.update("commentsCount", com.google.firebase.firestore.FieldValue.increment(1)).await()
    }

    fun getCommentsFlow(entryId: String): Flow<List<Map<String, Any>>> = callbackFlow {
        val subscription = db.collection("entries")
            .document(entryId)
            .collection("comments")
            .orderBy("createdAt", com.google.firebase.firestore.Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents?.map { it.data ?: emptyMap() } ?: emptyList()
                trySend(list)
            }
        awaitClose { subscription.remove() }
    }
}