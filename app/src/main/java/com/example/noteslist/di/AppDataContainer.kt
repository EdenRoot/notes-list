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
import com.example.noteslist.domain.usecase.impl.AddNoteUseCaseImpl
import com.example.noteslist.domain.usecase.impl.DeleteNoteUseCaseImpl
import com.example.noteslist.domain.usecase.impl.GetAllNotesUseCaseImpl
import com.example.noteslist.domain.usecase.impl.GetNoteByIdUseCaseImpl
import com.example.noteslist.domain.usecase.impl.UpdateNoteReadStatusUseCaseImpl
import com.example.noteslist.domain.usecase.impl.UpdateNoteUseCaseImpl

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
        GetAllNotesUseCaseImpl(notesRepository)
    }
    override val addNoteUseCase: AddNoteUseCase by lazy {
        AddNoteUseCaseImpl(notesRepository)
    }
    override val deleteNoteUseCase: DeleteNoteUseCase by lazy {
        DeleteNoteUseCaseImpl(notesRepository)
    }
    override val getNoteByIdUseCase: GetNoteByIdUseCase by lazy {
        GetNoteByIdUseCaseImpl(notesRepository)
    }
    override val updateNoteUseCase: UpdateNoteUseCase by lazy {
        UpdateNoteUseCaseImpl(notesRepository)
    }
    override val updateNoteReadStatusUseCase: UpdateNoteReadStatusUseCase by lazy {
        UpdateNoteReadStatusUseCaseImpl(notesRepository)
    }
}