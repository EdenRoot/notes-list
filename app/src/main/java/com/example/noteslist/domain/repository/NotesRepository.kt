package com.example.noteslist.domain.repository

import com.example.noteslist.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface NotesRepository {

    fun getItems(): Flow<List<Note>>

    fun getNoteById(id: Int): Flow<Note>

    suspend fun addNote(note: Note)

    suspend fun updateNote(note: Note)

    suspend fun deleteNote(note: Note)

    suspend fun updateReadStatus(id: Int, isRead: Boolean)
}