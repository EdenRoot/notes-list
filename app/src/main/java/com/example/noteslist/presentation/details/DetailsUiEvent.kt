package com.example.noteslist.presentation.details

sealed interface DetailsUiEvent {
    data class OnChangeImportantStatus(val isImportant: Boolean) : DetailsUiEvent
    data class OnTitleChanged(val title: String) : DetailsUiEvent
    data class OnTextNoteChanged(val textNote: String) : DetailsUiEvent
    data object OnSaveClicked : DetailsUiEvent
    data object OnDeleteClicked : DetailsUiEvent
}