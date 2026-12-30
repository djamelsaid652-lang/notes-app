package com.example.notes.ui.screens.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notes.data.model.Note
import com.example.notes.data.repository.NotesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NotesViewModel(private val repository: NotesRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val notes = repository.load()
            _uiState.update { it.copy(isLoading = false, notes = notes) }
        }
    }

    fun addNote(text: String) {
        if (text.isBlank()) return
        val note = Note(id = System.currentTimeMillis(), text = text.trim())
        setNotes(listOf(note) + _uiState.value.notes)
    }

    fun deleteNote(id: Long) = setNotes(_uiState.value.notes.filterNot { it.id == id })

    private fun setNotes(notes: List<Note>) {
        _uiState.update { it.copy(notes = notes) }
        repository.save(notes)
    }
}
