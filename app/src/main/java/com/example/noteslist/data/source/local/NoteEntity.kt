package com.example.noteslist.data.source.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo("id")
    val id: Int = 0,

    @ColumnInfo("title")
    val title: String,

    @ColumnInfo("text_note")
    val textNote: String,

    @ColumnInfo("is_read")
    val isRead: Boolean = false,

    @ColumnInfo("is_important")
    val isImportant: Boolean = false,

    @ColumnInfo("time_stamp")
    val timeStamp: Long
)