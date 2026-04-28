package com.example.noteslist.presentation.home

import com.example.noteslist.domain.model.Note
import java.time.LocalDate

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data object Empty : HomeUiState
    data class Content(val groupedNotes: Map<LocalDate, List<Note>>) : HomeUiState
}