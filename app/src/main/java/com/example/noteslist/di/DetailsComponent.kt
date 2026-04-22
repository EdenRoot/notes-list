package com.example.noteslist.di

import com.example.noteslist.presentation.details.DetailsFragment
import dagger.Subcomponent

@Subcomponent
interface DetailsComponent {
    fun inject(fragment: DetailsFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): DetailsComponent
    }
}