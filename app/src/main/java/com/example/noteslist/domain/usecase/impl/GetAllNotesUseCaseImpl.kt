package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.domain.model.Note
import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.GetAllNotesUseCase
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllNotesUseCaseImpl @Inject constructor(
    private val notesRepository: NotesRepository
) : GetAllNotesUseCase {
    override fun execute(): Flow<List<Note>> = notesRepository.getItems()
}