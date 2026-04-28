package com.example.noteslist.di

import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.SetOnboardingShownUseCase
import com.example.noteslist.domain.usecase.impl.SetOnboardingShownUseCaseImpl

class OnboardingContainer(
    private val appSettingsRepository: AppSettingsRepository
) {
    val setOnboardingShownUseCase: SetOnboardingShownUseCase by lazy {
        SetOnboardingShownUseCaseImpl(appSettingsRepository)
    }
}