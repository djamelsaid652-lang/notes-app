package com.example.notes.ui.screens.notes

import com.example.notes.data.model.Note

data class NotesUiState(
    val isLoading: Boolean = true,
    val notes: List<Note> = emptyList()
)
