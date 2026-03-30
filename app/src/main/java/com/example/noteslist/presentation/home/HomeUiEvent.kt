package com.example.noteslist.presentation.home

import com.example.noteslist.domain.model.Note

sealed interface HomeUiEvent {
    data class OnChangeReadStatus(val note: Note) : HomeUiEvent
}