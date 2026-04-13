package com.example.noteslist.presentation.details

sealed interface DetailsUiEvent {
    data class OnChangeImportantStatus(val isImportant: Boolean) : DetailsUiEvent
    data class OnTitleChanged(val title: String) : DetailsUiEvent
    data class OnTextNoteChanged(val textNote: String) : DetailsUiEvent
    data class OnSaveClicked(val onSuccess: () -> Unit) : DetailsUiEvent
    data object OnDeleteClicked : DetailsUiEvent
}