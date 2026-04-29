package com.example.noteslist.presentation.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.usecase.AddNoteUseCase
import com.example.noteslist.domain.usecase.DeleteNoteUseCase
import com.example.noteslist.domain.usecase.GetNoteByIdUseCase
import com.example.noteslist.domain.usecase.UpdateNoteUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class DetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val updateNoteUseCase: UpdateNoteUseCase,
    private val getNoteByIdUseCase: GetNoteByIdUseCase,
    private val addNoteUseCase: AddNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase
) : ViewModel() {
    private val noteId: String? = savedStateHandle["noteId"]

    private var initialNote: Note? = null

    val isChanged: Boolean
        get() {
            val state = _uiState.value as? DetailsUiState.Content ?: return false
            return if (initialNote == null) state.title.isNotBlank() || state.textNote.isNotBlank()
            else state.title != initialNote?.title ||
                    state.textNote != initialNote?.textNote ||
                    state.isImportant != initialNote?.isImportant
        }

    private val _uiState = MutableStateFlow<DetailsUiState>(
        DetailsUiState.Loading
    )

    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    init {
        if (noteId != null) loadNote(noteId.toInt())
        else setupNewNote()
    }

    fun handleEvent(event: DetailsUiEvent) {
        when (event) {
            is DetailsUiEvent.OnChangeImportantStatus -> setImportant(event.isImportant)
            is DetailsUiEvent.OnTitleChanged -> setTitle(event.title)
            is DetailsUiEvent.OnTextNoteChanged -> setTextNote(event.textNote)
            is DetailsUiEvent.OnSaveClicked -> addOrUpdateNote(noteId)
            is DetailsUiEvent.OnDeleteClicked -> deleteNote()
        }
    }

    private fun setupNewNote() {
        val localDateNow = LocalDateTime.now()
        _uiState.value = DetailsUiState.Content(
            id = 0,
            title = "",
            textNote = "",
            date = localDateNow.format(DateTimeFormatter.ofPattern("dd.MM.yy")),
            localDate = localDateNow,
            isEditMode = false,
            isTitleError = false,
            isTitleTooLongError = false,
            isRead = false,
            isImportant = false
        )
    }

    private fun loadNote(noteId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val note = getNoteByIdUseCase.execute(noteId).first()
            initialNote = note
            _uiState.update {
                DetailsUiState.Content(
                    id = noteId,
                    isRead = note.isRead,
                    isImportant = note.isImportant,
                    title = note.title,
                    textNote = note.textNote,
                    date = note.localDate
                        .format(DateTimeFormatter.ofPattern("dd.MM.yy")),
                    localDate = note.localDate,
                    isEditMode = true,
                    isTitleError = false,
                    isTitleTooLongError = note.title.length > TITLE_MAX_LENGTH
                )
            }
        }
    }

    private fun setImportant(isImportant: Boolean) {
        _uiState.update { state ->
            if (state is DetailsUiState.Content) state.copy(isImportant = isImportant)
            else state
        }
    }

    private fun setTitle(title: String) {
        _uiState.update { state ->
            if (state is DetailsUiState.Content) {
                state.copy(
                    title = title,
                    isTitleError = false,
                    isTitleTooLongError = title.length > TITLE_MAX_LENGTH
                )
            } else state
        }
    }

    private fun setTextNote(textNote: String) {
        _uiState.update { state ->
            if (state is DetailsUiState.Content) state.copy(textNote = textNote)
            else state
        }
    }

    private fun addOrUpdateNote(noteId: String?) {
        val state = _uiState.value

        if (state is DetailsUiState.Content) {
            if (state.title.isBlank()) {
                _uiState.update { state.copy(isTitleError = true) }
                return
            }

            if (state.title.length > TITLE_MAX_LENGTH) {
                _uiState.update { state.copy(isTitleTooLongError = true) }
                return
            }

            GlobalScope.launch(Dispatchers.IO) {
                val note = Note(
                    id = state.id,
                    title = state.title,
                    textNote = state.textNote,
                    isRead = state.isRead,
                    isImportant = state.isImportant,
                    localDate = state.localDate
                )

                if (noteId != null) {
                    updateNoteUseCase.execute(note)
                } else addNoteUseCase.execute(note)

                initialNote = note
            }
        }
    }

    private fun deleteNote() {
        val note = initialNote ?: return

        GlobalScope.launch(Dispatchers.IO) {
            deleteNoteUseCase.execute(note)
        }
    }

    companion object {
        private const val TITLE_MAX_LENGTH = 34
    }
}