package com.example.noteslist.di

import com.example.noteslist.presentation.home.HomeFragment
import dagger.Subcomponent

@Subcomponent(
    modules = [
        HomeUseCaseModule::class,
        HomeViewModelModule::class,
        ViewModelInitializerModule::class
    ]
)
interface HomeComponent {
    fun inject(fragment: HomeFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): HomeComponent
    }
}