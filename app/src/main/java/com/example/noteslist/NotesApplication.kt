package com.example.noteslist

import android.app.Application
import com.example.noteslist.di.ApplicationComponent
import com.example.noteslist.di.DaggerApplicationComponent

class NotesApplication : Application() {
    lateinit var appComponent: ApplicationComponent
        private set

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerApplicationComponent
            .factory()
            .create(this)
    }
}