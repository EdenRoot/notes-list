package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.UpdateNoteUseCase
import javax.inject.Inject

class UpdateNoteUseCaseImpl @Inject constructor(
    private val notesRepository: NotesRepository
) : UpdateNoteUseCase {
    override suspend fun execute(note: Note) {
        notesRepository.updateNote(note)
    }
}