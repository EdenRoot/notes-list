package com.example.noteslist.presentation.recycler.utils

import com.example.noteslist.domain.model.Note
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Locale

fun Note.getDate(): LocalDate = LocalDate.parse(timeStamp.substring(0, 10))

fun Note.timestampToMillis(): Long {
    return try {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
        sdf.parse(timeStamp)?.time ?: 0L
    } catch (_: Exception) {
        0L
    }
}