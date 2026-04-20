package com.example.noteslist.di

import com.example.noteslist.data.source.local.NotesLocalDataSource
import com.example.noteslist.data.source.local.NotesLocalDataSourceImpl
import dagger.Binds
import dagger.Module

@Module
interface DataSourceModule {

    @Binds
    fun bindNotesLocalDataSource(
        impl: NotesLocalDataSourceImpl
    ): NotesLocalDataSource
}