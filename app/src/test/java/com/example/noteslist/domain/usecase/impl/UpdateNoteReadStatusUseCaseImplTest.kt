package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.createNote
import com.example.noteslist.domain.repository.NotesRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class UpdateNoteReadStatusUseCaseImplTest {

    private val notesRepository: NotesRepository = mockk()
    private val updateNoteReadStatusUseCase = UpdateNoteReadStatusUseCaseImpl(notesRepository)

    @Test
    fun `when execute called then repository updateStatus called with correct params`() = runTest {

        val note = createNote()

        coEvery { notesRepository.updateReadStatus(note.id, note.isRead) } returns Unit

        updateNoteReadStatusUseCase.execute(note.id, note.isRead)

        coVerify(exactly = 1) { notesRepository.updateReadStatus(note.id, note.isRead) }
    }
}