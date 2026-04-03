package com.example.noteslist.domain.usecase

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository

class UpdateNoteUseCase(
    private val notesRepository: NotesRepository
) {
    suspend fun execute(note: Note) {
        notesRepository.updateNote(note)
    }
}