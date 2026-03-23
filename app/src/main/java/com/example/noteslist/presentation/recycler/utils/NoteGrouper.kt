package com.example.noteslist.presentation.recycler.utils

import com.example.noteslist.domain.model.Note
import com.example.noteslist.presentation.recycler.ListItem
import java.time.format.DateTimeFormatter

object NoteGrouper {
    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy")

    fun groupNotes(notes: List<Note>): List<ListItem> {
        val sorted = notes.sortedByDescending { it.localDate }

        val groupedByDate = sorted.groupBy { it.localDate }

        val result = mutableListOf<ListItem>()

        groupedByDate.forEach { (date, notesOnDate) ->
            result.add(ListItem.DateHeader(date.format(formatter)))

            val (important, normal) = notesOnDate.partition { it.isImportant }

            important.forEach { note ->
                result.add(ListItem.ImportantNoteItem(note))
            }

            if (normal.isNotEmpty()) {
                result.add(ListItem.NormalNoteStackItem(normal))
            }
        }
        return result
    }
}