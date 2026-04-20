package com.example.noteslist.domain.usecase

import com.example.noteslist.domain.model.Note

interface DeleteNoteUseCase {
    suspend fun execute(note: Note)
}