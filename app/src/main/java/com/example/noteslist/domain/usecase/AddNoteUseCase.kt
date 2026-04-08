package com.example.noteslist.domain.usecase

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import java.time.LocalDateTime

class AddNoteUseCase(
    private val notesRepository: NotesRepository
) {
    suspend fun execute(note: Note) {
        notesRepository.addNote(note)
    }
}