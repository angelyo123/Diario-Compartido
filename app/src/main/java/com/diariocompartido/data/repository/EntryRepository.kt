package com.diariocompartido.data.repository

import com.diariocompartido.domain.model.Entry
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class EntryRepository {
    private val db = FirebaseFirestore.getInstance()

    suspend fun addEntry(entry: Entry): Result<Unit> {
        return try {
            db.collection("entries").add(entry).await()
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
}