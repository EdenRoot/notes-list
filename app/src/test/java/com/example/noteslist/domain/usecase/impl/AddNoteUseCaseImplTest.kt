package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.createNote
import com.example.noteslist.domain.repository.NotesRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class AddNoteUseCaseImplTest {

    private val notesRepository: NotesRepository = mockk()
    private val addNoteUseCase = AddNoteUseCaseImpl(notesRepository)

    @Test
    fun `given note when execute called then call repository addNote`() = runTest {
        val note = createNote()
        coEvery { notesRepository.addNote(note) } returns Unit

        addNoteUseCase.execute(note)
        coVerify(exactly = 1) { notesRepository.addNote(note) }
    }
}