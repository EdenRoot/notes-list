package com.example.noteslist.di

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.ViewModelInitializer
import dagger.Module
import dagger.Provides

@Module
object ViewModelInitializerModule {

    @Provides
    fun provideViewModelFactory(
        initializers: Set<@JvmSuppressWildcards ViewModelInitializer<*>>
    ): ViewModelProvider.Factory {
        return ViewModelProvider.Factory.from(*initializers.toTypedArray())
    }
}