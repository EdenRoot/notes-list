package com.example.noteslist.di

import com.example.noteslist.domain.usecase.GetAllNotesUseCase
import com.example.noteslist.domain.usecase.UpdateNoteReadStatusUseCase
import com.example.noteslist.domain.usecase.impl.GetAllNotesUseCaseImpl
import com.example.noteslist.domain.usecase.impl.UpdateNoteReadStatusUseCaseImpl
import dagger.Binds
import dagger.Module

@Module
interface HomeUseCaseModule {

    @Binds
    fun bindGetAllNotesUseCase(
        impl: GetAllNotesUseCaseImpl
    ): GetAllNotesUseCase

    @Binds
    fun bindUpdateNoteReadStatusUseCase(
        impl: UpdateNoteReadStatusUseCaseImpl
    ): UpdateNoteReadStatusUseCase
}