package com.example.noteslist.domain.usecase.impl

import app.cash.turbine.test
import com.example.noteslist.createNote
import com.example.noteslist.domain.repository.NotesRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GetNoteByIdUseCaseImplTest {

    private val notesRepository: NotesRepository = mockk()
    private val getNoteByIdUseCase = GetNoteByIdUseCaseImpl(notesRepository)

    @Test
    fun `given repository returns note flow when execute called then return same note`() = runTest {

        val noteId = 67
        val expectedNote = createNote(id = noteId)
        val noteFlow = flowOf(expectedNote)

        coEvery { notesRepository.getNoteById(noteId) } returns noteFlow

        getNoteByIdUseCase.execute(noteId).test {
            val actualNote = awaitItem()

            assertEquals(expectedNote, actualNote)
            assertEquals(noteId, actualNote.id)

            awaitComplete()
        }

        coVerify(exactly = 1) { notesRepository.getNoteById(noteId) }
    }
}