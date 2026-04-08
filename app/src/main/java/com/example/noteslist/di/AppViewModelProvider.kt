package com.example.noteslist.di

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.noteslist.NotesApplication
import com.example.noteslist.domain.usecase.AddNoteUseCase
import com.example.noteslist.domain.usecase.GetNoteByIdUseCase
import com.example.noteslist.domain.usecase.UpdateNoteUseCase
import com.example.noteslist.presentation.details.DetailsViewModel
import com.example.noteslist.presentation.home.HomeViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(
                notesApplication().container.getAllNotesUseCase,
                notesApplication().container.updateNoteReadStatusUseCase
            )
        }

        initializer {
            DetailsViewModel(
                createSavedStateHandle(),
                notesApplication().container.updateNoteUseCase,
                notesApplication().container.getNoteByIdUseCase,
                notesApplication().container.addNoteUseCase
            )
        }
    }
}

fun CreationExtras.notesApplication(): NotesApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as NotesApplication)