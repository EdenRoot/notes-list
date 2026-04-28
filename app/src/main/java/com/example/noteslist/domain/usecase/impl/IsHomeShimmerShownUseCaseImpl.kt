package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.IsHomeShimmerShownUseCase
import kotlinx.coroutines.flow.Flow

class IsHomeShimmerShownUseCaseImpl(
    private val appSettingsRepository: AppSettingsRepository
) : IsHomeShimmerShownUseCase {
    override fun execute(): Flow<Boolean> = appSettingsRepository.isHomeShimmerShown()
}