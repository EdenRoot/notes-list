package com.example.noteslist.di

import com.example.noteslist.domain.usecase.AddNoteUseCase
import com.example.noteslist.domain.usecase.DeleteNoteUseCase
import com.example.noteslist.domain.usecase.GetNoteByIdUseCase
import com.example.noteslist.domain.usecase.UpdateNoteUseCase
import com.example.noteslist.domain.usecase.impl.AddNoteUseCaseImpl
import com.example.noteslist.domain.usecase.impl.DeleteNoteUseCaseImpl
import com.example.noteslist.domain.usecase.impl.GetNoteByIdUseCaseImpl
import com.example.noteslist.domain.usecase.impl.UpdateNoteUseCaseImpl
import dagger.Binds
import dagger.Module

@Module
interface DetailsUseCaseModule {

    @Binds
    fun bindGetNoteByIdUseCase(
        impl: GetNoteByIdUseCaseImpl
    ): GetNoteByIdUseCase

    @Binds
    fun bindAddNoteUseCase(
        impl: AddNoteUseCaseImpl
    ): AddNoteUseCase

    @Binds
    fun bindDeleteNoteUseCase(
        impl: DeleteNoteUseCaseImpl
    ): DeleteNoteUseCase

    @Binds
    fun bindUpdateNoteUseCase(
        impl: UpdateNoteUseCaseImpl
    ): UpdateNoteUseCase
}