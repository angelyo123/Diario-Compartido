package com.diariocompartido.data.repository

import com.diariocompartido.domain.model.Comment
import com.diariocompartido.domain.model.Entry
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import org.w3c.dom.Text
import java.util.UUID
import com.google.firebase.storage.FirebaseStorage
import android.net.Uri
import kotlin.text.set
import kotlin.toString

class EntryRepository {

    private val db = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance() // 👈 inicializa Storage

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

    suspend fun toggleLike(entryId: String, userId: String){
        val entryRef= db.collection("entries").document(entryId)
        db.runTransaction { tx->
            val snapshot= tx.get(entryRef)
            val currentLikes= snapshot.get("likes") as? List<String> ?:emptyList()
            val updateLikes= if(currentLikes.contains(userId)) {
                currentLikes - userId
            }else{
                currentLikes + userId
            }
            tx.update(entryRef, "likes", updateLikes)
        }.await()
    }

    suspend fun addComment(entryId: String, userId: String, text: String) {
        val commentsRef = db.collection("entries")
            .document(entryId)
            .collection("comments")

        val commentId = UUID.randomUUID().toString()
        val comment = Comment(
            id = commentId,
            authorId = userId,
            text = text,
            createdAt = System.currentTimeMillis()
        )

        commentsRef.document(commentId).set(comment).await()

        // incrementar contador en la entrada
        val entryRef = db.collection("entries").document(entryId)
        entryRef.update("commentsCount", com.google.firebase.firestore.FieldValue.increment(1)).await()
    }


    fun getCommentsFlow(entryId: String): Flow<List<Comment>> = callbackFlow {
        val subscription = db.collection("entries")
            .document(entryId)
            .collection("comments")
            .orderBy("createdAt", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val list = snapshot?.documents
                    ?.mapNotNull { it.toObject(Comment::class.java) } ?: emptyList()
                trySend(list)
            }
        awaitClose { subscription.remove() }
    }

    suspend fun addEntryWithImage(entry: Entry, imageUri: Uri?): Result<Unit> {
        return try {
            var imageUrl: String? = null

            if (imageUri != null) {
                val ref = storage.reference.child("entries/${entry.id}.jpg")
                ref.putFile(imageUri).await()  // 👈 sube la foto
                imageUrl = ref.downloadUrl.await().toString() // 👈 obtiene la URL pública
            }

            val entryWithImage = entry.copy(imageUrl = imageUrl)

            db.collection("entries")
                .document(entry.id)
                .set(entryWithImage)
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}