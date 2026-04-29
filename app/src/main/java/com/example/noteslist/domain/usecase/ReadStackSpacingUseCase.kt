package com.example.noteslist.domain.usecase

import kotlinx.coroutines.flow.Flow

interface ReadStackSpacingUseCase {
    fun execute(): Flow<Int>
}