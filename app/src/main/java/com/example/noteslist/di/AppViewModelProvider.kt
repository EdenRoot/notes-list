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
import com.example.noteslist.presentation.settings.SettingsViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {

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

        initializer {

            val homeContainer = HomeContainer(
                appSettingsRepository = notesApplication().container.appSettingsRepository,
                notesRepository = notesApplication().container.notesRepository
            )

            HomeViewModel(
                homeContainer.getAllNotesUseCase,
                homeContainer.updateNoteReadStatusUseCase,
                homeContainer.isHomeShimmerShownUseCase,
                homeContainer.setHomeShimmerShownUseCase,
                homeContainer.readStackSpacingUseCase,
                homeContainer.readStackMaxVisibleUseCase
            )
        }

        initializer {

            val settingsContainer = SettingsContainer(
                appSettingsRepository = notesApplication().container.appSettingsRepository,
            )

            SettingsViewModel(
                settingsContainer.readStackSpacingUseCase,
                settingsContainer.saveStackSpacingUseCase,
                settingsContainer.readStackMaxVisibleUseCase,
                settingsContainer.saveStackMaxVisibleUseCase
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