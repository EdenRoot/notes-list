package com.example.noteslist.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteslist.domain.usecase.ReadStackMaxVisibleUseCase
import com.example.noteslist.domain.usecase.ReadStackSpacingUseCase
import com.example.noteslist.domain.usecase.SaveStackMaxVisibleUseCase
import com.example.noteslist.domain.usecase.SaveStackSpacingUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SettingsViewModel(
    readStackSpacingUseCase: ReadStackSpacingUseCase,
    private val saveStackSpacingUseCase: SaveStackSpacingUseCase,
    readStackMaxVisibleUseCase: ReadStackMaxVisibleUseCase,
    private val saveStackMaxVisibleUseCase: SaveStackMaxVisibleUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    private var spacingSaveJob: Job? = null
    private var maxVisibleSaveJob: Job? = null

    init {
        viewModelScope.launch {
            combine(
                readStackSpacingUseCase.execute(),
                readStackMaxVisibleUseCase.execute()
            ) { spacing, maxVisible ->
                SettingsUiState(
                    stackSpacing = spacing,
                    stackMaxVisible = maxVisible
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun handleEvent(event: SettingsUiEvent) {
        when (event) {
            is SettingsUiEvent.OnStackSpacingChanged -> onStackSpacingChanged(event.value)
            is SettingsUiEvent.OnStackMaxVisibleChanged -> onStackMaxVisibleChanged(event.value)
        }
    }

    private fun onStackSpacingChanged(value: Int) {
        _uiState.update { it.copy(stackSpacing = value) }

        spacingSaveJob?.cancel()
        spacingSaveJob = viewModelScope.launch {
            delay(SAVE_SETTINGS_DELAY)
            saveStackSpacingUseCase.execute(value)
        }
    }

    private fun onStackMaxVisibleChanged(value: Int) {
        _uiState.update { it.copy(stackMaxVisible = value) }

        maxVisibleSaveJob?.cancel()
        maxVisibleSaveJob = viewModelScope.launch {
            delay(SAVE_SETTINGS_DELAY)
            saveStackMaxVisibleUseCase.execute(value)
        }
    }

    companion object {
        private const val SAVE_SETTINGS_DELAY = 200L
    }
}