package com.example.noteslist.di

import com.example.noteslist.data.source.local.NotesLocalDataSource
import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.AddNoteUseCase
import com.example.noteslist.domain.usecase.DeleteNoteUseCase
import com.example.noteslist.domain.usecase.GetAllNotesUseCase
import com.example.noteslist.domain.usecase.GetNoteByIdUseCase
import com.example.noteslist.domain.usecase.UpdateNoteReadStatusUseCase
import com.example.noteslist.domain.usecase.UpdateNoteUseCase

interface AppContainer {

    val notesRepository: NotesRepository

    val notesLocalDataSource: NotesLocalDataSource

    val getAllNotesUseCase: GetAllNotesUseCase
    val addNoteUseCase: AddNoteUseCase
    val deleteNoteUseCase: DeleteNoteUseCase
    val getNoteByIdUseCase: GetNoteByIdUseCase
    val updateNoteUseCase: UpdateNoteUseCase
    val updateNoteReadStatusUseCase: UpdateNoteReadStatusUseCase
}