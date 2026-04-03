package com.example.noteslist.domain.model

import java.time.LocalDateTime

data class Note(
    val id: Int,
    val title: String,
    val textNote: String,
    val isRead: Boolean,
    val isImportant: Boolean,
    val localDate: LocalDateTime
)
