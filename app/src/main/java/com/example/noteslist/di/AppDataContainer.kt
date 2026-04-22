package com.example.noteslist.di

import android.content.Context
import androidx.room.Room
import com.example.noteslist.data.repository.NotesRepositoryImpl
import com.example.noteslist.data.source.local.NoteRoomDatabase
import com.example.noteslist.data.source.local.NotesLocalDataSource
import com.example.noteslist.data.source.local.NotesLocalDataSourceImpl
import com.example.noteslist.domain.repository.NotesRepository

class AppDataContainer(context: Context) : AppContainer {
    private val notesRoomDatabase =
        Room.databaseBuilder(context, NoteRoomDatabase::class.java, "notes_list")
            //.createFromAsset("database/sample_data.db")
            .build()

    override val notesRepository: NotesRepository by lazy {
        NotesRepositoryImpl(notesLocalDataSource)
    }

    override val notesLocalDataSource: NotesLocalDataSource by lazy {
        NotesLocalDataSourceImpl(notesRoomDatabase.noteDao())
    }
}