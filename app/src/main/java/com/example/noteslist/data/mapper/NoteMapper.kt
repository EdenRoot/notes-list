package com.example.noteslist.data.mapper

import com.example.noteslist.data.source.local.NoteEntity
import com.example.noteslist.domain.model.Note
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

fun Note.toNoteEntity() = NoteEntity(
    id = id,
    title = title,
    textNote = textNote,
    isRead = isRead,
    isImportant = isImportant,
    timeStamp = localDate.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
)

fun NoteEntity.toNote() = Note(
    id = id,
    title = title,
    textNote = textNote,
    isRead = isRead,
    isImportant = isImportant,
    localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(timeStamp), ZoneId.systemDefault())
)