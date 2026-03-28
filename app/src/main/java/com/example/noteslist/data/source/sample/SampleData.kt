package com.example.noteslist.data.source.sample

import com.example.noteslist.domain.model.Note
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class SampleData {
    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
    fun getSampleItems(): List<Note> = listOf(
        Note(
            id = -1,
            title = "Важная встреча",
            textNote = "Сегодня будет важная лекция в T-Academy по теме \"Чистая архитектура\". " +
                    "Лекция относится к не менее важному " +
                    "блоку \"Архитектура и современный UI в Android\"",
            isRead = false,
            isImportant = true,
            localDate = LocalDateTime.parse("2026-03-11 10:00:00", formatter)
        ),
        Note(
            id = -2,
            title = "Список продуктов",
            textNote = "RedBull, Adrenalin, Burn, Volt",
            isRead = false,
            isImportant = false,
            localDate = LocalDateTime.parse("2026-03-11 11:00:00", formatter)
        ),
        Note(
            id = -3,
            title = "Заметка в стопке",
            textNote = "Не придумал текст, к сожалению",
            isRead = true,
            isImportant = false,
            localDate = LocalDateTime.parse("2026-03-11 12:00:00", formatter)
        ),
        Note(
            id = -4,
            title = "Дама сдавала в багаж",
            textNote = "Диван, Чемодан, Саквояж, Картину, Корзину, Картонку и маленькую собачонку.",
            isRead = false,
            isImportant = false,
            localDate = LocalDateTime.parse("2026-03-11 14:30:00", formatter)
        ),
        Note(
            id = -5,
            title = "Забрать посылку",
            textNote = "Приехала долгожданная плата для S10+, сегодня последний день хранения. " +
                    "Если сегодня подошел срок хранения, была ли эта плата такой долгожданной? " +
                    "Хмм...",
            isRead = false,
            isImportant = true,
            localDate = LocalDateTime.parse("2026-03-12 09:15:00", formatter)
        ),
        Note(
            id = -6,
            title = "Записаться в зал",
            textNote = "Кто такие \"подснежники\"?",
            isRead = true,
            isImportant = false,
            localDate = LocalDateTime.parse("2026-03-13 08:00:00", formatter)
        ),
        Note(
            id = -7,
            title = "Посмотреть фильм",
            textNote = "Фарго братьев Коэн, Большой Куш Гоблин",
            isRead = false,
            isImportant = false,
            localDate = LocalDateTime.parse("2026-03-13 09:00:00", formatter)
        ),
        Note(
            id = -8,
            title = "Пароль от Wi-Fi",
            textNote = "Кто хранит пароль от вайфай в заметках?",
            isRead = false,
            isImportant = false,
            localDate = LocalDateTime.parse("2026-03-13 10:00:00", formatter)
        ),
        Note(
            id = -9,
            title = "Заметка в стопке",
            textNote = "Не придумал текст, к сожалению",
            isRead = true,
            isImportant = false,
            localDate = LocalDateTime.parse("2026-03-13 11:00:00", formatter)
        ),
        Note(
            id = -10,
            title = "Тренировка сегодня",
            textNote = "Анжумания, прес качат, бегит",
            isRead = false,
            isImportant = true,
            localDate = LocalDateTime.parse("2026-03-14 18:30:00", formatter)
        ),
    )
}