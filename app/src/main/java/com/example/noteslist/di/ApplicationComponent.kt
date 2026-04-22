package com.example.noteslist.di

import android.content.Context
import com.example.noteslist.presentation.details.DetailsFragment
import com.example.noteslist.presentation.home.HomeFragment
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        ViewModelInitializerModule::class,
        UseCaseModule::class,
        RepositoryModule::class,
        DataSourceModule::class,
        RoomModule::class
    ]
)
interface ApplicationComponent {

    fun homeComponent(): HomeComponent.Factory

    fun detailsComponent(): DetailsComponent.Factory

    @Component.Factory
    interface Factory {
        fun create(
            @BindsInstance appContext: Context
        ): ApplicationComponent
    }
}