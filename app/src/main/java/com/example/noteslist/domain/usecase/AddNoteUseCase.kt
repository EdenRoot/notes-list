package com.example.noteslist.domain.usecase

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import java.time.LocalDateTime

class AddNoteUseCase(
    private val notesRepository: NotesRepository
) {
    suspend operator fun invoke(title: String, textNote: String, isImportant: Boolean = false) {
        val newNote = Note(
            id = 0,
            title = title,
            textNote = textNote,
            isRead = false,
            isImportant = isImportant,
            localDate = LocalDateTime.now()
        )
        notesRepository.addNote(newNote)
    }
}