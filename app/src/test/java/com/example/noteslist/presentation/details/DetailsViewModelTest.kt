package com.example.noteslist.presentation.details

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.example.noteslist.domain.usecase.AddNoteUseCase
import com.example.noteslist.domain.usecase.DeleteNoteUseCase
import com.example.noteslist.domain.usecase.GetNoteByIdUseCase
import com.example.noteslist.domain.usecase.UpdateNoteUseCase
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class DetailsViewModelTest {

    private val updateNoteUseCase: UpdateNoteUseCase = mockk()
    private val getNoteByIdUseCase: GetNoteByIdUseCase = mockk()
    private val addNoteUseCase: AddNoteUseCase = mockk()
    private val deleteNoteUseCase: DeleteNoteUseCase = mockk()

    private fun createViewModel(noteId: String? = null): DetailsViewModel {

        val savedStateHandle = SavedStateHandle().apply {
            if (noteId != null) set("noteId", noteId)
        }

        return DetailsViewModel(
            savedStateHandle = savedStateHandle,
            updateNoteUseCase = updateNoteUseCase,
            getNoteByIdUseCase = getNoteByIdUseCase,
            addNoteUseCase = addNoteUseCase,
            deleteNoteUseCase = deleteNoteUseCase
        )
    }

    @Test
    fun `when noteId is empty then new note is created (setupNewNote)`() = runTest {

        val viewModel = createViewModel(noteId = null)

        viewModel.uiState.test {
            val state = awaitItem() as DetailsUiState.Content
            assertEquals("", state.title)
            assertEquals(false, state.isEditMode)
            assertEquals(0, state.id)
        }
    }

    @Test
    fun `when header is empty then saving is not called and error is set`() = runTest {

        val viewModel = createViewModel(noteId = null)

        viewModel.handleEvent(DetailsUiEvent.OnSaveClicked)

        viewModel.uiState.test {
            val state = awaitItem() as DetailsUiState.Content
            assertEquals(true, state.isTitleError)
        }

        coVerify(exactly = 0) { addNoteUseCase.execute(any()) }
    }

    @Test
    fun `when the user enters text, isChanged becomes true`() {

        val viewModel = createViewModel(noteId = null)

        viewModel.handleEvent(DetailsUiEvent.OnTitleChanged("Something Title"))

        assertEquals(true, viewModel.isChanged)
    }

    @Test
    fun `when the data matches the initial data, isChanged remains false`() {

        val viewModel = createViewModel(noteId = null)

        viewModel.handleEvent(DetailsUiEvent.OnTitleChanged("А"))
        viewModel.handleEvent(DetailsUiEvent.OnTitleChanged(""))

        assertEquals(false, viewModel.isChanged)
    }

    @Test
    fun `when user starts typing after a header error then error disappears`() {

        val viewModel = createViewModel(noteId = null)

        viewModel.handleEvent(DetailsUiEvent.OnSaveClicked)

        val stateWithError = viewModel.uiState.value as DetailsUiState.Content
        assertEquals(true, stateWithError.isTitleError)

        viewModel.handleEvent(DetailsUiEvent.OnTitleChanged("Something Title"))

        val finalState = viewModel.uiState.value as DetailsUiState.Content
        assertEquals(false, finalState.isTitleError)
        assertEquals("Something Title", finalState.title)
    }

    @Test
    fun `when importance status changes then status is updated correctly`() {

        val viewModel = createViewModel(noteId = null)

        viewModel.handleEvent(DetailsUiEvent.OnChangeImportantStatus(true))

        val state = viewModel.uiState.value as DetailsUiState.Content
        assertEquals(true, state.isImportant)
    }
}