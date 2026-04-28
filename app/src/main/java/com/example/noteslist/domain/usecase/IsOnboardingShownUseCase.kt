package com.example.noteslist.domain.usecase

import kotlinx.coroutines.flow.Flow

interface IsOnboardingShownUseCase {
    fun execute(): Flow<Boolean>
}