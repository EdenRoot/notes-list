package com.example.noteslist.di

import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.ViewModelInitializer
import com.example.noteslist.presentation.details.DetailsViewModel
import dagger.Module
import dagger.Provides
import dagger.multibindings.IntoSet

@Module
object DetailsViewModelModule {

    @Provides
    @IntoSet
    fun provideDetailsViewModelInitializer(
        factory: DetailsViewModel.Factory
    ): ViewModelInitializer<*> {
        return ViewModelInitializer(DetailsViewModel::class) { factory.create(createSavedStateHandle()) }
    }
}