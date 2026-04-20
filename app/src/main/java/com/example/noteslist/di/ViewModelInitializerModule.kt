package com.example.noteslist.di

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.ViewModelInitializer
import com.example.noteslist.presentation.details.DetailsViewModel
import com.example.noteslist.presentation.home.HomeViewModel
import dagger.Module
import dagger.Provides
import dagger.multibindings.IntoSet
import javax.inject.Provider

@Module
object ViewModelInitializerModule {

    @Provides
    @IntoSet
    fun provideDetailsViewModelInitializer(
        factory: DetailsViewModel.Factory
    ): ViewModelInitializer<*> {
        return ViewModelInitializer(DetailsViewModel::class) { factory.create(createSavedStateHandle()) }
    }

    @Provides
    @IntoSet
    fun provideHomeViewModelInitializer(
        provider: Provider<HomeViewModel>
    ): ViewModelInitializer<*> {
        return ViewModelInitializer(HomeViewModel::class) { provider.get() }
    }

    @Provides
    fun provideViewModelFactory(
        initializers: Set<@JvmSuppressWildcards ViewModelInitializer<*>>
    ): ViewModelProvider.Factory {
        return ViewModelProvider.Factory.from(*initializers.toTypedArray())
    }
}