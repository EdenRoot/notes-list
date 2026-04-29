package com.example.noteslist.di

import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.usecase.ReadStackMaxVisibleUseCase
import com.example.noteslist.domain.usecase.ReadStackSpacingUseCase
import com.example.noteslist.domain.usecase.SaveStackMaxVisibleUseCase
import com.example.noteslist.domain.usecase.SaveStackSpacingUseCase
import com.example.noteslist.domain.usecase.impl.ReadStackMaxVisibleUseCaseImpl
import com.example.noteslist.domain.usecase.impl.ReadStackSpacingUseCaseImpl
import com.example.noteslist.domain.usecase.impl.SaveStackMaxVisibleUseCaseImpl
import com.example.noteslist.domain.usecase.impl.SaveStackSpacingUseCaseImpl

class SettingsContainer(
    private val appSettingsRepository: AppSettingsRepository
) {
    val readStackSpacingUseCase: ReadStackSpacingUseCase by lazy {
        ReadStackSpacingUseCaseImpl(appSettingsRepository)
    }

    val saveStackSpacingUseCase: SaveStackSpacingUseCase by lazy {
        SaveStackSpacingUseCaseImpl(appSettingsRepository)
    }

    val readStackMaxVisibleUseCase: ReadStackMaxVisibleUseCase by lazy {
        ReadStackMaxVisibleUseCaseImpl(appSettingsRepository)
    }

    val saveStackMaxVisibleUseCase: SaveStackMaxVisibleUseCase by lazy {
        SaveStackMaxVisibleUseCaseImpl(appSettingsRepository)
    }
}