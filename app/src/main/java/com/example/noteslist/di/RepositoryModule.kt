package com.example.noteslist.di

import com.example.noteslist.data.repository.NotesRepositoryImpl
import com.example.noteslist.domain.repository.NotesRepository
import dagger.Binds
import dagger.Module

@Module
interface RepositoryModule {

    @Binds
    fun bindNotesRepository(
        impl: NotesRepositoryImpl
    ): NotesRepository
}