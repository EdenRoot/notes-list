package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.GetNoteByIdUseCase
import kotlinx.coroutines.flow.Flow

class GetNoteByIdUseCaseImpl(
    private val noteRepository: NotesRepository
) : GetNoteByIdUseCase {
    override fun execute(id: Int): Flow<Note> = noteRepository.getNoteById(id)
}