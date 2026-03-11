package com.example.noteslist

import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.noteslist.data.NotesListRepositoryImpl
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.presentation.components.NoteCardView

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    val repositoryItems = NotesListRepositoryImpl().getItems()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val stackItem = repositoryItems.subList(0, 3)

        for (note in stackItem) {

            val noteCard = NoteCardView(this)

            noteCard.layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                (200 * resources.displayMetrics.density).toInt()
            )

            noteCard.note = note

            binding.noteStack.addNote(
                noteCard,
                System.currentTimeMillis()
            )
        }
    }
}