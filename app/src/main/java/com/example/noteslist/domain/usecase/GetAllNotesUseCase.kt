package com.example.noteslist.domain.usecase

import com.example.noteslist.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface GetAllNotesUseCase {
    fun execute(): Flow<List<Note>>
}