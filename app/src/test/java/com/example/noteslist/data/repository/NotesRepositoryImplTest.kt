package com.example.noteslist.data.repository

import app.cash.turbine.test
import com.example.noteslist.createNote
import com.example.noteslist.data.source.local.NotesLocalDataSource
import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class NotesRepositoryImplTest {

    private val notesLocalDataSource: NotesLocalDataSource = mockk()
    private val notesRepository: NotesRepository = NotesRepositoryImpl(notesLocalDataSource)

    @Test
    fun `given data source returns flow when getItems called then return same flow`() = runTest {

        val notesList = listOf(createNote(id = 1), createNote(id = 2))
        val notesListFlow: Flow<List<Note>> = flowOf(notesList)

        coEvery { notesLocalDataSource.getAllNotes() } returns notesListFlow

        notesRepository.getItems().test {
            val actualList = awaitItem()

            assertEquals(notesList, actualList)
            assertEquals(notesList[0].title, actualList[0].title)

            awaitComplete()
        }

        coVerify(exactly = 1) { notesLocalDataSource.getAllNotes() }
    }

    @Test
    fun `given data source returns note flow when getNoteById called then return same flow`() = runTest {

        val noteId = 67
        val expectedNote = createNote(id = noteId)
        val noteFlow = flowOf(expectedNote)

        coEvery { notesLocalDataSource.getNoteById(noteId) } returns noteFlow

        notesRepository.getNoteById(noteId).test {
            val actualNote = awaitItem()

            assertEquals(expectedNote, actualNote)
            assertEquals(noteId, actualNote.id)

            awaitComplete()
        }

        coVerify(exactly = 1) { notesLocalDataSource.getNoteById(noteId) }
    }

    @Test
    fun `when addNote called then call data source addNote`() = runTest {
        val note = createNote()
        coEvery { notesLocalDataSource.insertNote(note) } returns Unit

        notesRepository.addNote(note)
        coVerify(exactly = 1) { notesLocalDataSource.insertNote(note) }
    }

    @Test
    fun `when deleteNote called then call data source deleteNote`() = runTest {
        val note = createNote()
        coEvery { notesLocalDataSource.deleteNote(note) } returns Unit

        notesRepository.deleteNote(note)
        coVerify(exactly = 1) { notesLocalDataSource.deleteNote(note) }
    }

    @Test
    fun `when updateNote called then call data source updateNote`() = runTest {
        val note = createNote()
        coEvery { notesLocalDataSource.updateNote(note) } returns Unit

        notesRepository.updateNote(note)
        coVerify(exactly = 1) { notesLocalDataSource.updateNote(note) }
    }

    @Test
    fun `when updateReadStatus called then call data source updateReadStatus`() = runTest {

        val note = createNote()

        coEvery { notesLocalDataSource.updateReadStatus(note.id, note.isRead) } returns Unit

        notesRepository.updateReadStatus(note.id, note.isRead)

        coVerify(exactly = 1) { notesLocalDataSource.updateReadStatus(note.id, note.isRead) }
    }
}
