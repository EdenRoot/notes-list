package com.example.noteslist.domain.usecase

interface UpdateNoteReadStatusUseCase {
    suspend fun execute(id: Int, isRead: Boolean)
}