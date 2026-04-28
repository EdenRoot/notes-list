package com.example.noteslist.di

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.noteslist.MainViewModel
import com.example.noteslist.NotesApplication
import com.example.noteslist.presentation.details.DetailsViewModel
import com.example.noteslist.presentation.home.HomeViewModel
import com.example.noteslist.presentation.onboarding.OnboardingViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {

            val homeContainer = HomeContainer(notesApplication().container.notesRepository)
            val mainContainer = MainContainer(notesApplication().container.appSettingsRepository)

            MainViewModel(
                mainContainer.isOnboardingShownUseCase
            )
        }

        initializer {

            val onboardingContainer =
                OnboardingContainer(notesApplication().container.appSettingsRepository)

            OnboardingViewModel(
                onboardingContainer.setOnboardingShownUseCase
            )
        }


            HomeViewModel(
                homeContainer.getAllNotesUseCase,
                homeContainer.updateNoteReadStatusUseCase
            )
        }

        initializer {

            val detailsContainer = DetailsContainer(notesApplication().container.notesRepository)

            DetailsViewModel(
                createSavedStateHandle(),
                detailsContainer.updateNoteUseCase,
                detailsContainer.getNoteByIdUseCase,
                detailsContainer.addNoteUseCase,
                detailsContainer.deleteNoteUseCase
            )
        }
    }
}

fun CreationExtras.notesApplication(): NotesApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as NotesApplication)