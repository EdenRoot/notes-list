package com.example.noteslist.domain.usecase.impl

import androidx.datastore.preferences.core.Preferences
import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.SetOnboardingShownUseCase

class SetOnboardingShownUseCaseImpl(
    private val appSettingsRepository: AppSettingsRepository
) : SetOnboardingShownUseCase {
    override suspend fun execute(): Preferences = appSettingsRepository.setOnboardingShown()
}