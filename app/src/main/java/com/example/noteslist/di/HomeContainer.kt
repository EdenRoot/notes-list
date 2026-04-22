package com.example.noteslist.di

import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.GetAllNotesUseCase
import com.example.noteslist.domain.usecase.UpdateNoteReadStatusUseCase
import com.example.noteslist.domain.usecase.impl.GetAllNotesUseCaseImpl
import com.example.noteslist.domain.usecase.impl.UpdateNoteReadStatusUseCaseImpl

class HomeContainer(
    private val notesRepository: NotesRepository
) {

    val getAllNotesUseCase: GetAllNotesUseCase by lazy {
        GetAllNotesUseCaseImpl(notesRepository)
    }

    val updateNoteReadStatusUseCase: UpdateNoteReadStatusUseCase by lazy {
        UpdateNoteReadStatusUseCaseImpl(notesRepository)
    }
}