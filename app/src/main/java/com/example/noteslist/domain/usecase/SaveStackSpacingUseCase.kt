package com.example.noteslist.domain.usecase

import androidx.datastore.preferences.core.Preferences

interface SaveStackSpacingUseCase {
    suspend fun execute(value: Int): Preferences
}