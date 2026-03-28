package com.example.noteslist.data.repository

import com.example.noteslist.data.source.local.NotesLocalDataSource
import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import kotlinx.coroutines.flow.Flow

class NotesRepositoryImpl(
    private val localDataSource: NotesLocalDataSource
) : NotesRepository {
    override fun getItems(): Flow<List<Note>> =
        localDataSource.getAllNotes()

    override fun getNoteById(id: Int): Flow<Note> =
        localDataSource.getNoteById(id)

    override suspend fun addNote(note: Note) =
        localDataSource.insertNote(note)

    override suspend fun updateNote(note: Note) =
        localDataSource.updateNote(note)

    override suspend fun deleteNote(note: Note) =
        localDataSource.deleteNote(note)

    override suspend fun updateReadStatus(id: Int, isRead: Boolean) =
        localDataSource.updateReadStatus(id, isRead)
}