package com.example.noteslist.domain.usecase

import com.example.noteslist.domain.repository.NotesRepository

class UpdateNoteReadStatusUseCase(
    private val notesRepository: NotesRepository
) {
    suspend operator fun invoke(id: Int, isRead: Boolean) =
        notesRepository.updateReadStatus(id, isRead)
}