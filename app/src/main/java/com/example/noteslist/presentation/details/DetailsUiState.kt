package com.example.noteslist.presentation.details

import java.time.LocalDateTime

sealed interface DetailsUiState {
    data class Content(
        val id: Int = 0,
        val isRead: Boolean = false,
        val isImportant: Boolean = false,
        val title: String = "",
        val textNote: String = "",
        val date: String = "--",
        val localDate: LocalDateTime? = null,
        val isTitleError: Boolean = false,
        val isEditMode: Boolean = false,
    ) : DetailsUiState
}