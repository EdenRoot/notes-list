package com.example.noteslist.di

import android.content.Context
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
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