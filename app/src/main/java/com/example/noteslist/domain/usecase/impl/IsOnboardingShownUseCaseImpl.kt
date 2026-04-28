package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.IsOnboardingShownUseCase
import kotlinx.coroutines.flow.Flow

class IsOnboardingShownUseCaseImpl(
    private val appSettingsRepository: AppSettingsRepository
) : IsOnboardingShownUseCase {
    override fun execute(): Flow<Boolean> = appSettingsRepository.isOnboardingShown()
}