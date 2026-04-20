package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.DeleteNoteUseCase
import javax.inject.Inject

class DeleteNoteUseCaseImpl @Inject constructor(
    private val notesRepository: NotesRepository
) : DeleteNoteUseCase {
    override suspend fun execute(note: Note) = notesRepository.deleteNote(note)
}