package com.example.noteslist.presentation.settings

sealed interface SettingsUiEvent {
    data class OnStackSpacingChanged(val value: Int) : SettingsUiEvent
    data class OnStackMaxVisibleChanged(val value: Int) : SettingsUiEvent
}