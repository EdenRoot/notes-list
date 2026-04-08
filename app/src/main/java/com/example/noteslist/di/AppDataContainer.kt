package com.example.noteslist.di

import android.content.Context
import androidx.room.Room
import com.example.noteslist.data.repository.NotesRepositoryImpl
import com.example.noteslist.data.source.local.NoteRoomDatabase
import com.example.noteslist.data.source.local.NotesLocalDataSource
import com.example.noteslist.data.source.local.NotesLocalDataSourceImpl
import com.example.noteslist.domain.repository.NotesRepository
import com.example.noteslist.domain.usecase.AddNoteUseCase
import com.example.noteslist.domain.usecase.DeleteNoteUseCase
import com.example.noteslist.domain.usecase.GetAllNotesUseCase
import com.example.noteslist.domain.usecase.GetNoteByIdUseCase
import com.example.noteslist.domain.usecase.UpdateNoteReadStatusUseCase
import com.example.noteslist.domain.usecase.UpdateNoteUseCase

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

    override val getAllNotesUseCase: GetAllNotesUseCase by lazy {
        GetAllNotesUseCase(notesRepository)
    }
    override val addNoteUseCase: AddNoteUseCase by lazy {
        AddNoteUseCase(notesRepository)
    }
    override val deleteNoteUseCase: DeleteNoteUseCase by lazy {
        DeleteNoteUseCase(notesRepository)
    }
    override val getNoteByIdUseCase: GetNoteByIdUseCase by lazy {
        GetNoteByIdUseCase(notesRepository)
    }
    override val updateNoteUseCase: UpdateNoteUseCase by lazy {
        UpdateNoteUseCase(notesRepository)
    }
    override val updateNoteReadStatusUseCase: UpdateNoteReadStatusUseCase by lazy {
        UpdateNoteReadStatusUseCase(notesRepository)
    }
}