package com.example.noteslist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.data.NotesListRepositoryImpl
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.domain.model.Note
import com.example.noteslist.presentation.recycler.DateHeaderDelegate
import com.example.noteslist.presentation.recycler.DelegatingAdapter
import com.example.noteslist.presentation.recycler.ImportantNoteDelegate
import com.example.noteslist.presentation.recycler.NoteStackDelegate
import com.example.noteslist.presentation.recycler.utils.NoteGrouper

class MainActivity : AppCompatActivity() {
    val repository = NotesListRepositoryImpl()
    val repositoryItems = repository.getItems()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: DelegatingAdapter
    private var notes: List<Note> = emptyList()

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val onNoteReadChanged = { updatedNote: Note ->
            notes = notes.map { if (it.id == updatedNote.id) updatedNote else it }
            val groupedItems = NoteGrouper.groupNotes(notes)
            adapter.submitList(groupedItems)
        }

        val delegates = listOf(
            DateHeaderDelegate(),
            ImportantNoteDelegate(onNoteReadChanged),
            NoteStackDelegate(onNoteReadChanged)
        )
        adapter = DelegatingAdapter(delegates)
        recyclerView.adapter = adapter

        loadNotes()
    }

    private fun loadNotes() {
        notes = repositoryItems
        val groupedItems = NoteGrouper.groupNotes(notes)
        adapter.submitList(groupedItems)
    }
}