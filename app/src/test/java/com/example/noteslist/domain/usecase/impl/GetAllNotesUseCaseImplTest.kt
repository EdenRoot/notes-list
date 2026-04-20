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

class GetAllNotesUseCaseImplTest {

    private val notesRepository: NotesRepository = mockk()
    private val getAllNotesUseCase = GetAllNotesUseCaseImpl(notesRepository)

    @Test
    fun `given repository has notes flow when execute called then return same flow`() = runTest {

        val notes = listOf(createNote(id = 21), createNote(id = 22))
        val notesFlow = flowOf(notes)

        coEvery { notesRepository.getItems() } returns notesFlow

        getAllNotesUseCase.execute().test {
            val actualNotes = awaitItem()

            assertEquals(notes, actualNotes)
            assertEquals(2, actualNotes.size)

            awaitComplete()
        }

        coVerify(exactly = 1) { notesRepository.getItems() }
    }
}