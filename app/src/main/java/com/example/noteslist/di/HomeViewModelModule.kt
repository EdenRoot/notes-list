package com.example.noteslist.di

import androidx.lifecycle.viewmodel.ViewModelInitializer
import com.example.noteslist.presentation.home.HomeViewModel
import dagger.Module
import dagger.Provides
import dagger.multibindings.IntoSet
import javax.inject.Provider

@Module
object HomeViewModelModule {

    @Provides
    @IntoSet
    fun provideHomeViewModelInitializer(
        provider: Provider<HomeViewModel>
    ): ViewModelInitializer<*> {
        return ViewModelInitializer(HomeViewModel::class) { provider.get() }
    }
}