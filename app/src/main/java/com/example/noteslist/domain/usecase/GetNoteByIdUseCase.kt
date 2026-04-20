package com.example.noteslist.domain.usecase

import com.example.noteslist.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface GetNoteByIdUseCase {
    fun execute(id: Int): Flow<Note>
}