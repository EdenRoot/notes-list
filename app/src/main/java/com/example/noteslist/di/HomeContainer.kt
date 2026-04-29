package com.example.noteslist.di

import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.GetAllNotesUseCase
import com.example.noteslist.domain.usecase.IsHomeShimmerShownUseCase
import com.example.noteslist.domain.usecase.ReadStackMaxVisibleUseCase
import com.example.noteslist.domain.usecase.ReadStackSpacingUseCase
import com.example.noteslist.domain.usecase.SetHomeShimmerShownUseCase
import com.example.noteslist.domain.usecase.UpdateNoteReadStatusUseCase
import com.example.noteslist.domain.usecase.impl.GetAllNotesUseCaseImpl
import com.example.noteslist.domain.usecase.impl.IsHomeShimmerShownUseCaseImpl
import com.example.noteslist.domain.usecase.impl.ReadStackMaxVisibleUseCaseImpl
import com.example.noteslist.domain.usecase.impl.ReadStackSpacingUseCaseImpl
import com.example.noteslist.domain.usecase.impl.SetHomeShimmerShownUseCaseImpl
import com.example.noteslist.domain.usecase.impl.UpdateNoteReadStatusUseCaseImpl

class HomeContainer(
    private val appSettingsRepository: AppSettingsRepository,
    private val notesRepository: NotesRepository
) {

    val getAllNotesUseCase: GetAllNotesUseCase by lazy {
        GetAllNotesUseCaseImpl(notesRepository)
    }

    val updateNoteReadStatusUseCase: UpdateNoteReadStatusUseCase by lazy {
        UpdateNoteReadStatusUseCaseImpl(notesRepository)
    }

    val isHomeShimmerShownUseCase: IsHomeShimmerShownUseCase by lazy {
        IsHomeShimmerShownUseCaseImpl(appSettingsRepository)
    }

    val setHomeShimmerShownUseCase: SetHomeShimmerShownUseCase by lazy {
        SetHomeShimmerShownUseCaseImpl(appSettingsRepository)
    }

    val readStackSpacingUseCase: ReadStackSpacingUseCase by lazy {
        ReadStackSpacingUseCaseImpl(appSettingsRepository)
    }

    val readStackMaxVisibleUseCase: ReadStackMaxVisibleUseCase by lazy {
        ReadStackMaxVisibleUseCaseImpl(appSettingsRepository)
    }
}