package com.example.noteslist.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.usecase.GetAllNotesUseCase
import com.example.noteslist.domain.usecase.IsHomeShimmerShownUseCase
import com.example.noteslist.domain.usecase.ReadStackMaxVisibleUseCase
import com.example.noteslist.domain.usecase.ReadStackSpacingUseCase
import com.example.noteslist.domain.usecase.SetHomeShimmerShownUseCase
import com.example.noteslist.domain.usecase.UpdateNoteReadStatusUseCase
import com.example.noteslist.presentation.settings.StackSettings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(
    getAllNotesUseCase: GetAllNotesUseCase,
    private val updateNoteReadStatusUseCase: UpdateNoteReadStatusUseCase,
    private val isHomeShimmerShownUseCase: IsHomeShimmerShownUseCase,
    private val setHomeShimmerShownUseCase: SetHomeShimmerShownUseCase,
    readStackSpacingUseCase: ReadStackSpacingUseCase,
    readStackMaxVisibleUseCase: ReadStackMaxVisibleUseCase
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")

    val homeUiState: StateFlow<HomeUiState> = combine(
        getAllNotesUseCase.execute(),
        searchQuery
            .debounce(DEBOUNCE_TIMEOUT)
            .map { it.trim() }
            .distinctUntilChanged()
    ) { notesList, query ->
        filterAndGroupNotes(notesList, query)
    }
        .flowOn(Dispatchers.Default)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = HomeUiState.Loading
        )

    private val _shouldShowShimmer = MutableStateFlow(false)
    val shouldShowShimmer: StateFlow<Boolean> = _shouldShowShimmer.asStateFlow()

    val stackSettings: StateFlow<StackSettings> = combine(
        readStackSpacingUseCase.execute(),
        readStackMaxVisibleUseCase.execute()
    ) { spacing, maxVisible ->
        StackSettings(
            spacingDp = spacing,
            maxVisible = maxVisible
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
        initialValue = StackSettings(
            spacingDp = 30,
            maxVisible = 4
        )
    )

    init {
        viewModelScope.launch {
            _shouldShowShimmer.value = !isHomeShimmerShownUseCase.execute().first()
        }
    }

    fun onSearchQueryChanged(query: String) {
        searchQuery.value = query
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

    private fun filterAndGroupNotes(notes: List<Note>, query: String): HomeUiState {
        val filtered =
            if (query.isEmpty()) notes
            else notes.filter { it.title.contains(query, ignoreCase = true) }

        return if (filtered.isEmpty()) {
            HomeUiState.Empty
        } else {
            val grouped = filtered.groupBy { it.localDate.toLocalDate() }
            HomeUiState.Content(grouped)
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
        private const val DEBOUNCE_TIMEOUT = 200L
    }
}