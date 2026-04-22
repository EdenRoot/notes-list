package com.example.noteslist.di

import com.example.noteslist.presentation.details.DetailsFragment
import com.example.noteslist.presentation.home.HomeFragment
import dagger.Subcomponent

@Subcomponent
interface HomeComponent {
    fun inject(fragment: HomeFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): HomeComponent
    }
}