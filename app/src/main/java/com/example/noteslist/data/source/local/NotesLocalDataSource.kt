package com.example.noteslist.data.source.local

import com.example.noteslist.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface NotesLocalDataSource {

    fun getAllNotes(): Flow<List<Note>>

    fun getNoteById(id: Int): Flow<Note>

    suspend fun insertNote(note: Note)

    suspend fun updateNote(note: Note)

    suspend fun deleteNote(note: Note)

    suspend fun updateReadStatus(id: Int, isRead: Boolean)
}