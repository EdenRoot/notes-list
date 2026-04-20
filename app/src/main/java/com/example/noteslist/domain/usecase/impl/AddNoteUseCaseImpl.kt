package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.AddNoteUseCase
import javax.inject.Inject

class AddNoteUseCaseImpl @Inject constructor(
    private val notesRepository: NotesRepository
) : AddNoteUseCase {
    override suspend fun execute(note: Note) {
        notesRepository.addNote(note)
    }
}