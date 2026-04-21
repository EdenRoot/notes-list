package com.example.noteslist

import com.example.noteslist.data.source.local.NoteEntity
import java.time.LocalDateTime

fun createNoteEntity(
    id: Int = 1,
    title: String = "Test Title",
    textNote: String = "Test Description",
    isRead: Boolean = false,
    isImportant: Boolean = true,
    timeStamp: Long = 1776637987000L
) = NoteEntity(id, title, textNote, isRead, isImportant, timeStamp)