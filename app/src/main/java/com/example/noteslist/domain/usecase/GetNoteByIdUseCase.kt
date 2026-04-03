package com.example.noteslist.domain.usecase

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import kotlinx.coroutines.flow.Flow

class GetNoteByIdUseCase(
    private val noteRepository: NotesRepository
) {
    fun execute(id: Int): Flow<Note> = noteRepository.getNoteById(id)
}