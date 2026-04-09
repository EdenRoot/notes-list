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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDateTime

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

    init {
        if (noteId != null) loadNote(noteId.toInt())
    }

    private val _uiState = MutableStateFlow<DetailsUiState>(
        DetailsUiState.Content()
    )
    val uiState = _uiState.asStateFlow()

    fun handleEvent(event: DetailsUiEvent) {
        when (event) {
            is DetailsUiEvent.OnChangeImportantStatus -> setImportant(event.isImportant)
            is DetailsUiEvent.OnTitleChanged -> setTitle(event.title)
            is DetailsUiEvent.OnTextNoteChanged -> setTextNote(event.textNote)
            is DetailsUiEvent.OnSaveClicked -> addOrUpdateNote(noteId, event.onSuccess)
            is DetailsUiEvent.OnDeleteClicked -> deleteNote()
        }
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
                    localDate = note.localDate,
                    isEditMode = true,
                    isTitleError = false
                )
            }
        }
    }

    private fun setImportant(isImportant: Boolean) {
        _uiState.update {
            (it as DetailsUiState.Content).copy(isImportant = isImportant)
        }
    }

    private fun setTitle(title: String) {
        _uiState.update {
            (it as DetailsUiState.Content).copy(
                title = title,
                isTitleError = false
            )
        }
    }

    private fun setTextNote(textNote: String) {
        _uiState.update {
            (it as DetailsUiState.Content).copy(textNote = textNote)
        }
    }

    private fun addOrUpdateNote(noteId: String?, onSuccess: () -> Unit) {
        val state = _uiState.value as DetailsUiState.Content

        if (state.title.isBlank()) {
            _uiState.update { state.copy(isTitleError = true) }
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            val note = Note(
                id = state.id,
                title = state.title,
                textNote = state.textNote,
                isRead = state.isRead,
                isImportant = state.isImportant,
                localDate = state.localDate ?: LocalDateTime.now()
            )

            if (noteId != null) {
                updateNoteUseCase.execute(note)
            } else addNoteUseCase.execute(note)

            initialNote = note

            withContext(Dispatchers.Main) {
                onSuccess()
            }
        }
    }

    private fun deleteNote() {
        val note = initialNote ?: return
        viewModelScope.launch(Dispatchers.IO) {
            deleteNoteUseCase.execute(note)
        }
    }
}