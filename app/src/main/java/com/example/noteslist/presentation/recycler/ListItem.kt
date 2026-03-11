package com.example.noteslist.presentation.recycler

import com.example.noteslist.domain.model.Note
import java.time.LocalDate

sealed class ListItem {
    data class DateHeader(val date: LocalDate) : ListItem()
    data class ImportantNoteItem(val note: Note) : ListItem()
    data class NormalNoteStackItem(val notes: List<Note>) : ListItem()
}