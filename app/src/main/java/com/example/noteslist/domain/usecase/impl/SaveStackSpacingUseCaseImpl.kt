package com.example.noteslist.domain.usecase.impl

import androidx.datastore.preferences.core.Preferences
import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.SaveStackSpacingUseCase

class SaveStackSpacingUseCaseImpl(
    private val appSettingsRepository: AppSettingsRepository
) : SaveStackSpacingUseCase {
    override suspend fun execute(value: Int): Preferences =
        appSettingsRepository.saveStackSpacing(value)
}