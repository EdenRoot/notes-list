package com.example.noteslist.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.usecase.GetAllNotesUseCase
import com.example.noteslist.domain.usecase.UpdateNoteReadStatusUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

class HomeViewModel @Inject constructor(
    getAllNotesUseCase: GetAllNotesUseCase,
    private val updateNoteReadStatusUseCase: UpdateNoteReadStatusUseCase
) : ViewModel() {

    val homeUiState: StateFlow<HomeUiState> = getAllNotesUseCase.execute().map { notesList ->
        if (notesList.isNotEmpty()) {
            val grouped = notesList.groupBy { it.localDate.toLocalDate() }
            HomeUiState.Content(grouped)
        } else HomeUiState.Empty
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
        initialValue = HomeUiState.Empty
    )

    fun handleEvent(event: HomeUiEvent) {
        when (event) {
            is HomeUiEvent.OnChangeReadStatus -> changeReadStatus(event.note)
        }
    }

    private fun changeReadStatus(note: Note) {
        viewModelScope.launch(Dispatchers.IO) {
            updateNoteReadStatusUseCase.execute(note.id, !note.isRead)
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}