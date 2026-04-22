package com.example.noteslist.di

import com.example.noteslist.data.source.local.NotesLocalDataSource
import com.example.noteslist.domain.repository.NotesRepository

interface AppContainer {

    val notesRepository: NotesRepository

    val notesLocalDataSource: NotesLocalDataSource
}