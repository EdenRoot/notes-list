package com.example.noteslist.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.usecase.GetAllNotesUseCase
import com.example.noteslist.domain.usecase.IsHomeShimmerShownUseCase
import com.example.noteslist.domain.usecase.SetHomeShimmerShownUseCase
import com.example.noteslist.domain.usecase.UpdateNoteReadStatusUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    getAllNotesUseCase: GetAllNotesUseCase,
    private val updateNoteReadStatusUseCase: UpdateNoteReadStatusUseCase,
    private val isHomeShimmerShownUseCase: IsHomeShimmerShownUseCase,
    private val setHomeShimmerShownUseCase: SetHomeShimmerShownUseCase
) : ViewModel() {

    val homeUiState: StateFlow<HomeUiState> = getAllNotesUseCase.execute().map { notesList ->
        if (notesList.isNotEmpty()) {
            val grouped = notesList.groupBy { it.localDate.toLocalDate() }
            HomeUiState.Content(grouped)
        } else HomeUiState.Empty
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
        initialValue = HomeUiState.Loading
    )

    private val _shouldShowShimmer = MutableStateFlow(false)
    val shouldShowShimmer: StateFlow<Boolean> = _shouldShowShimmer.asStateFlow()

    init {
        viewModelScope.launch {
            _shouldShowShimmer.value = !isHomeShimmerShownUseCase.execute().first()
        }
    }

    fun markHomeShimmerShown() {
        viewModelScope.launch {
            setHomeShimmerShownUseCase.execute()
            _shouldShowShimmer.value = false
        }
    }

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