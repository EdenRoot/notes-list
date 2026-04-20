package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.createNote
import com.example.noteslist.domain.repository.NotesRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class DeleteNoteUseCaseImplTest {
    private val notesRepository: NotesRepository = mockk()
    private val deleteNoteUseCase = DeleteNoteUseCaseImpl(notesRepository)

    @Test
    fun `when execute called then repository deleteNote called`() = runTest {
        val note = createNote()
        coEvery { notesRepository.deleteNote(note) } returns Unit

        deleteNoteUseCase.execute(note)
        coVerify(exactly = 1) { notesRepository.deleteNote(note) }
    }
}