package com.example.noteslist.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.room.Room
import com.example.noteslist.data.repository.AppSettingsRepositoryImpl
import com.example.noteslist.data.repository.NotesRepositoryImpl
import com.example.noteslist.data.source.local.NoteRoomDatabase
import com.example.noteslist.data.source.local.NotesLocalDataSource
import com.example.noteslist.data.source.local.NotesLocalDataSourceImpl
import com.example.noteslist.data.source.storage.AppSettingsDataSource
import com.example.noteslist.data.source.storage.AppSettingsDataSourceImpl
import com.example.noteslist.data.source.storage.DataStoreManager
import com.example.noteslist.domain.repository.AppSettingsRepository
import com.example.noteslist.domain.repository.NotesRepository

class AppDataContainer(context: Context) : AppContainer {
    private val notesRoomDatabase: NoteRoomDatabase by lazy {
        Room.databaseBuilder(context, NoteRoomDatabase::class.java, "notes_list")
            //.createFromAsset("database/sample_data.db")
            .build()
    }

    private val appSettingsDataStore: DataStore<Preferences> by lazy {
        PreferenceDataStoreFactory.create(
            produceFile = {
                context.applicationContext.filesDir.resolve("app_settings.preferences_pb")
            }
        )
    }

    private val dataStoreManager by lazy {
        DataStoreManager(appSettingsDataStore)
    }

    override val notesRepository: NotesRepository by lazy {
        NotesRepositoryImpl(notesLocalDataSource)
    }

    override val appSettingsRepository: AppSettingsRepository by lazy {
        AppSettingsRepositoryImpl(appSettingsDataSource)
    }

    override val notesLocalDataSource: NotesLocalDataSource by lazy {
        NotesLocalDataSourceImpl(notesRoomDatabase.noteDao())
    }

    override val appSettingsDataSource: AppSettingsDataSource by lazy {
        AppSettingsDataSourceImpl(dataStoreManager)
    }
}