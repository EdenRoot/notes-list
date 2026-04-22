package com.example.noteslist.presentation.home

import app.cash.turbine.test
import com.example.noteslist.createNote
import com.example.noteslist.domain.usecase.GetAllNotesUseCase
import com.example.noteslist.domain.usecase.UpdateNoteReadStatusUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.confirmVerified
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class HomeViewModelTest {

    private val getAllNotesUseCase: GetAllNotesUseCase = mockk()
    private val updateNoteReadStatusUseCase: UpdateNoteReadStatusUseCase = mockk()

    private lateinit var viewModel: HomeViewModel

    @Test
    fun `when OnChangeReadStatus event received, should call updateNoteReadStatusUseCase`() = runTest {
        coEvery { getAllNotesUseCase.execute() } returns flowOf(emptyList())

        viewModel = HomeViewModel(getAllNotesUseCase, updateNoteReadStatusUseCase)

        val noteId = 1
        val noteReadStatus = false
        val note = createNote(id = noteId, isRead = noteReadStatus)

        coEvery { updateNoteReadStatusUseCase.execute(any(), any()) } returns Unit

        viewModel.handleEvent(HomeUiEvent.OnChangeReadStatus(note))

        coVerify(exactly = 1) {
            updateNoteReadStatusUseCase.execute(1, true)
        }
    }

    @Test
    fun `when getAllNotesUseCase emits empty list, homeUiState should be Empty`() = runTest {
        coEvery { getAllNotesUseCase.execute() } returns flowOf(emptyList())

        viewModel = HomeViewModel(getAllNotesUseCase, updateNoteReadStatusUseCase)

        viewModel.homeUiState.test {
            assertEquals(HomeUiState.Empty, awaitItem())
            expectNoEvents()
        }
    }

    @Test
    fun `when user changes status Note, the required UseCase is called`() = runTest {
        coEvery { getAllNotesUseCase.execute() } returns flowOf(emptyList())

        viewModel = HomeViewModel(getAllNotesUseCase, updateNoteReadStatusUseCase)

        val noteId = 1
        val noteReadStatus = false
        val note = createNote(id = noteId, isRead = noteReadStatus)

        coEvery { updateNoteReadStatusUseCase.execute(any(), any()) } returns Unit

        viewModel.handleEvent(HomeUiEvent.OnChangeReadStatus(note))

        coVerify(exactly = 1) {
            updateNoteReadStatusUseCase.execute(note.id, true)
        }

        confirmVerified(updateNoteReadStatusUseCase)
    }
}