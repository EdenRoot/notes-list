package com.example.noteslist.domain.usecase

import androidx.datastore.preferences.core.Preferences

interface SetHomeShimmerShownUseCase {
    suspend fun execute(): Preferences
}