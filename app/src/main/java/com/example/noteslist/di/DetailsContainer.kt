package com.example.noteslist.di

import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.AddNoteUseCase
import com.example.noteslist.domain.usecase.DeleteNoteUseCase
import com.example.noteslist.domain.usecase.GetNoteByIdUseCase
import com.example.noteslist.domain.usecase.UpdateNoteUseCase
import com.example.noteslist.domain.usecase.impl.AddNoteUseCaseImpl
import com.example.noteslist.domain.usecase.impl.DeleteNoteUseCaseImpl
import com.example.noteslist.domain.usecase.impl.GetNoteByIdUseCaseImpl
import com.example.noteslist.domain.usecase.impl.UpdateNoteUseCaseImpl

class DetailsContainer(
    private val notesRepository: NotesRepository
) {

    val getNoteByIdUseCase: GetNoteByIdUseCase by lazy {
        GetNoteByIdUseCaseImpl(notesRepository)
    }
    val addNoteUseCase: AddNoteUseCase by lazy {
        AddNoteUseCaseImpl(notesRepository)
    }
    val deleteNoteUseCase: DeleteNoteUseCase by lazy {
        DeleteNoteUseCaseImpl(notesRepository)
    }
    val updateNoteUseCase: UpdateNoteUseCase by lazy {
        UpdateNoteUseCaseImpl(notesRepository)
    }
}