package com.example.noteslist.domain.usecase

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import kotlinx.coroutines.flow.Flow

class GetAllNotesUseCase(
    private val notesRepository: NotesRepository
) {
    fun execute(): Flow<List<Note>> = notesRepository.getItems()
}