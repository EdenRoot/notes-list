package com.example.noteslist.domain.usecase.impl

import androidx.datastore.preferences.core.Preferences
import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.SetHomeShimmerShownUseCase

class SetHomeShimmerShownUseCaseImpl(
    private val appSettingsRepository: AppSettingsRepository
) : SetHomeShimmerShownUseCase {
    override suspend fun execute(): Preferences = appSettingsRepository.setHomeShimmerShown()
}