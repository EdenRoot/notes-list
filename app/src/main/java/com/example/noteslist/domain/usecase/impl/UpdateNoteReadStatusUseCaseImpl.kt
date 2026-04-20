package com.example.noteslist.domain.usecase.impl

import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.UpdateNoteReadStatusUseCase
import javax.inject.Inject

class UpdateNoteReadStatusUseCaseImpl @Inject constructor(
    private val notesRepository: NotesRepository
) : UpdateNoteReadStatusUseCase {
    override suspend fun execute(id: Int, isRead: Boolean) =
        notesRepository.updateReadStatus(id, isRead)
}