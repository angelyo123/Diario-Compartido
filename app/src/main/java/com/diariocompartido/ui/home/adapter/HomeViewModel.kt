package com.diariocompartido.ui.home.adapter

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.diariocompartido.data.repository.EntryRepository
import com.diariocompartido.domain.model.Entry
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
}