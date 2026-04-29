package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.ReadStackMaxVisibleUseCase
import kotlinx.coroutines.flow.Flow

class ReadStackMaxVisibleUseCaseImpl(
    private val appSettingsRepository: AppSettingsRepository
) : ReadStackMaxVisibleUseCase {
    override fun execute(): Flow<Int> = appSettingsRepository.readStackMaxVisible()
}