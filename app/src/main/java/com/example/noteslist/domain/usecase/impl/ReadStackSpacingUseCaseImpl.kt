package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.ReadStackSpacingUseCase
import kotlinx.coroutines.flow.Flow

class ReadStackSpacingUseCaseImpl(
    private val appSettingsRepository: AppSettingsRepository
) : ReadStackSpacingUseCase {
    override fun execute(): Flow<Int> = appSettingsRepository.readStackSpacing()
}