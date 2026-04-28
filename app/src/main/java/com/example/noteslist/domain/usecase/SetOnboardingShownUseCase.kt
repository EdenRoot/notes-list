package com.example.noteslist.domain.usecase

import androidx.datastore.preferences.core.Preferences

interface SetOnboardingShownUseCase {
    suspend fun execute(): Preferences
}