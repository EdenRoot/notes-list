package com.example.noteslist.data.source.local

import app.cash.turbine.test
import com.example.noteslist.createNote
import com.example.noteslist.createNoteEntity
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

class NotesLocalDataSourceImplTest {

    private val noteDao: NoteDao = mockk()

    private val notesLocalDataSource: NotesLocalDataSource = NotesLocalDataSourceImpl(noteDao)

    @Test
    fun `given dao returns entities when getAllNotes called then return mapped domain notes`() = runTest {
        val entityList = listOf(createNoteEntity(id = 1), createNoteEntity(id = 2))
        val notesList = listOf(createNote(id = 1), createNote(id = 2))

        coEvery { noteDao.getAllNotes() } returns flowOf(entityList)

        notesLocalDataSource.getAllNotes().test {
            val actualNotes = awaitItem()

            assertEquals(notesList, actualNotes)
            assertEquals(notesList[0].title, actualNotes[0].title)

            awaitComplete()
        }

        coVerify(exactly = 1) { noteDao.getAllNotes() }
    }

    @Test
    fun `given dao returns entity when getNoteById called then return mapped domain note`() = runTest {

        val noteId = 67
        val noteTimeStamp = 1776637987000L

        val expectedNoteEntity = createNoteEntity(id = noteId, timeStamp = noteTimeStamp)
        val expectedNote = createNote(id = noteId)

        val noteFlow = flowOf(expectedNoteEntity)

        coEvery { noteDao.getNoteById(noteId) } returns noteFlow

        notesLocalDataSource.getNoteById(noteId).test {
            val actualNote = awaitItem()

            assertEquals(expectedNote, actualNote)
            assertEquals(noteId, actualNote.id)

            awaitComplete()
        }

        coVerify(exactly = 1) { noteDao.getNoteById(noteId) }
    }

    @Test
    fun `when insertNote called then map to entity and call dao`() = runTest {
        val noteId = 1
        val noteLocalDate = LocalDateTime.of(2026, 4, 20, 1, 33, 7)
        val noteTimeStampExpected = 1776637987000L

        val note = createNote(id = noteId, localDate = noteLocalDate)
        coEvery { noteDao.insertNote(any()) } returns Unit

        notesLocalDataSource.insertNote(note)
        coVerify(exactly = 1) {
            noteDao.insertNote(match { it.id == 1 && it.timeStamp == noteTimeStampExpected })
        }
    }

    @Test
    fun `when updateNote called then map to entity and call dao`() = runTest {
        val note = createNote(id = 1)
        coEvery { noteDao.updateNote(any()) } returns Unit

        notesLocalDataSource.updateNote(note)
        coVerify(exactly = 1) { noteDao.updateNote(match { it.id == 1 }) }
    }

    @Test
    fun `when deleteNote called then map to entity and call dao`() = runTest {
        val note = createNote(id = 1)
        coEvery { noteDao.deleteNote(any()) } returns Unit

        notesLocalDataSource.deleteNote(note)

        coVerify(exactly = 1) { noteDao.deleteNote(match { it.id == 1 }) }
    }

    @Test
    fun `when updateReadStatus called then call dao updateReadStatus`() = runTest {
        val note = createNote()

        coEvery { noteDao.updateReadStatus(note.id, note.isRead) } returns Unit

        notesLocalDataSource.updateReadStatus(note.id, note.isRead)

        coVerify(exactly = 1) { noteDao.updateReadStatus(note.id, note.isRead) }
    }
}