package com.example.noteslist.domain.model

data class Note(
    val id: Int,
    val title: String,
    val textNote: String,
    val isRead: Boolean,
    val isImportant: Boolean,
    val timeStamp: String,
)
