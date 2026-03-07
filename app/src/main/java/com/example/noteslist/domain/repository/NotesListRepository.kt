package com.example.noteslist.domain.repository

import com.example.noteslist.domain.model.Note

interface NotesListRepository {

    fun getItems(): List<Note>
}