package com.example.noteslist.domain.usecase

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository

class UpdateNoteUseCase(
    private val notesRepository: NotesRepository
) {
    suspend fun execute(oldNote: Note, newTitle: String, newNoteText: String, isImportant: Boolean) {
        val updateNote = oldNote.copy(
            title = newTitle,
            textNote = newNoteText,
            isImportant = isImportant,
        )
        notesRepository.updateNote(updateNote)
    }
}