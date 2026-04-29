package com.example.noteslist.presentation.details

import java.time.LocalDateTime

sealed interface DetailsUiState {
    data object Loading : DetailsUiState

    data class Content(
        val id: Int,
        val isRead: Boolean,
        val isImportant: Boolean,
        val title: String,
        val textNote: String,
        val date: String,
        val localDate: LocalDateTime,
        val isTitleError: Boolean = false,
        val isTitleTooLongError: Boolean = false,
        val isEditMode: Boolean = false,
    ) : DetailsUiState
}