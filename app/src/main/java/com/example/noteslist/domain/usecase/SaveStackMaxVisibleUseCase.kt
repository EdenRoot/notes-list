package com.example.noteslist.domain.usecase

import androidx.datastore.preferences.core.Preferences

interface SaveStackMaxVisibleUseCase {
    suspend fun execute(value: Int): Preferences
}