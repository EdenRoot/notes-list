package com.example.noteslist.di

import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.IsOnboardingShownUseCase
import com.example.noteslist.domain.usecase.impl.IsOnboardingShownUseCaseImpl

class MainContainer(
    private val appSettingsRepository: AppSettingsRepository
) {
    val isOnboardingShownUseCase: IsOnboardingShownUseCase by lazy {
        IsOnboardingShownUseCaseImpl(appSettingsRepository)
    }
}