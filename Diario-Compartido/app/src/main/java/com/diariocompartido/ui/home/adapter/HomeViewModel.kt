package com.diariocompartido.ui.home.adapter

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.diariocompartido.data.repository.EntryRepository
import com.diariocompartido.domain.model.Entry
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    private val repo = EntryRepository()

    val entries: StateFlow<List<Entry>> =
        repo.getEntriesFlow()
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addEntry(entry: Entry) {
        viewModelScope.launch {
            repo.addEntry(entry)
        }
    }

    fun toggleLike(entryId: String, userId: String) {
        viewModelScope.launch {
            repo.toggleLike(entryId, userId)
        }
    }

    fun addComment(entryId: String, userId: String, text: String) {
        viewModelScope.launch {
            repo.addComment(entryId, userId, text)
        }
    }

    fun getCommentsFlow(entryId: String) = repo.getCommentsFlow(entryId) // Flow<List<Comment>>

    fun addEntryWithImage(entry: Entry, imageUri: Uri?): kotlinx.coroutines.Deferred<Result<Unit>> {
        return viewModelScope.async {
            repo.addEntryWithImage(entry, imageUri)
        }
    }



}