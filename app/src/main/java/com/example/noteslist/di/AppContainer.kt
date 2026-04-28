package com.example.noteslist.di

import com.example.noteslist.data.source.local.NotesLocalDataSource
import com.example.noteslist.data.source.storage.AppSettingsDataSource
import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.repository.NotesRepository

interface AppContainer {

    val notesRepository: NotesRepository

    val appSettingsRepository: AppSettingsRepository

    val notesLocalDataSource: NotesLocalDataSource

    val appSettingsDataSource: AppSettingsDataSource
}