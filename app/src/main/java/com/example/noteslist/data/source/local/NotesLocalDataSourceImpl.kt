package com.example.noteslist.data.source.local

import com.example.noteslist.data.mapper.toNote
import com.example.noteslist.data.mapper.toNoteEntity
import com.example.noteslist.domain.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotesLocalDataSourceImpl @Inject constructor(
    private val noteDao: NoteDao
) : NotesLocalDataSource {
    override fun getAllNotes(): Flow<List<Note>> =
        noteDao.getAllNotes().map { entityList -> entityList.map { it.toNote() } }

    override fun getNoteById(id: Int): Flow<Note> =
        noteDao.getNoteById(id).map { it.toNote() }

    override suspend fun insertNote(note: Note): Unit =
        noteDao.insertNote(note.toNoteEntity())

    override suspend fun updateNote(note: Note): Unit =
        noteDao.updateNote(note.toNoteEntity())

    override suspend fun deleteNote(note: Note): Unit =
        noteDao.deleteNote(note.toNoteEntity())

    override suspend fun updateReadStatus(id: Int, isRead: Boolean): Unit =
        noteDao.updateReadStatus(id, isRead)
}