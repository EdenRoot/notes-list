package com.example.noteslist.domain.usecase

import kotlinx.coroutines.flow.Flow

interface ReadStackMaxVisibleUseCase {
    fun execute(): Flow<Int>
}