package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.createNote
import com.example.noteslist.domain.repository.NotesRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class UpdateNoteUseCaseImplTest {

    private val notesRepository: NotesRepository = mockk()
    private val updateNoteUseCase = UpdateNoteUseCaseImpl(notesRepository)

    @Test
    fun `given note exists when update executed then repository should be called`() = runTest {
        val note = createNote()
        coEvery { notesRepository.updateNote(note) } returns Unit

        updateNoteUseCase.execute(note)
        coVerify(exactly = 1) { notesRepository.updateNote(note) }
    }
}