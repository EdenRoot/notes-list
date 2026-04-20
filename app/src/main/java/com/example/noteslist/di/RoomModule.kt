package com.example.noteslist.di

import android.content.Context
import androidx.room.Room
import com.example.noteslist.data.source.local.NoteDao
import com.example.noteslist.data.source.local.NoteRoomDatabase
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
object RoomModule {

    @Provides
    @Singleton
    fun provideNoteRoomDatabase(appContext: Context): NoteRoomDatabase =
        Room.databaseBuilder(
            appContext,
            NoteRoomDatabase::class.java,
            "notes_list"
        )
            //.createFromAsset("database/sample_data.db")
            .build()

    @Provides
    @Singleton
    fun provideNoteDao(database: NoteRoomDatabase): NoteDao = database.noteDao()
}