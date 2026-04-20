package com.example.noteslist

import com.example.noteslist.domain.model.Note
import java.time.LocalDateTime

fun createNote(
    id: Int = 1,
    title: String = "Test Title",
    textNote: String = "Test Description",
    isRead: Boolean = false,
    isImportant: Boolean = true,
    localDate: LocalDateTime = LocalDateTime.of(2026, 4, 20, 1, 33, 7)
) = Note(id, title, textNote, isRead, isImportant, localDate)