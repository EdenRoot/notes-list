package com.example.noteslist.domain.usecase

import kotlinx.coroutines.flow.Flow

interface IsHomeShimmerShownUseCase {
    fun execute(): Flow<Boolean>
}