package com.example.noteslist.domain.model

import java.time.LocalDate

data class Note(
    val id: Int,
    val title: String,
    val textNote: String,
    val isRead: Boolean,
    val isImportant: Boolean,
    val timeStamp: String,
    val localDate: LocalDate = LocalDate.parse(timeStamp.substring(0, 10))
)
