package com.example.noteslist.domain.usecase.impl

import androidx.datastore.preferences.core.Preferences
import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.SaveStackMaxVisibleUseCase

class SaveStackMaxVisibleUseCaseImpl(
    private val appSettingsRepository: AppSettingsRepository
) : SaveStackMaxVisibleUseCase {
    override suspend fun execute(value: Int): Preferences =
        appSettingsRepository.saveStackMaxVisible(value)
}