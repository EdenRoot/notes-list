package com.example.noteslist

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.databinding.ActivityMainBinding
import com.example.noteslist.di.AppViewModelProvider
import com.example.noteslist.domain.model.Note
import com.example.noteslist.presentation.home.HomeUiEvent
import com.example.noteslist.presentation.home.HomeUiState
import com.example.noteslist.presentation.home.HomeViewModel
import com.example.noteslist.presentation.recycler.DateHeaderDelegate
import com.example.noteslist.presentation.recycler.DelegatingAdapter
import com.example.noteslist.presentation.recycler.ImportantNoteDelegate
import com.example.noteslist.presentation.recycler.NoteStackDelegate
import com.example.noteslist.presentation.recycler.utils.NoteGrouper
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: DelegatingAdapter
    private lateinit var binding: ActivityMainBinding

    private val viewModel: HomeViewModel by viewModels {
        AppViewModelProvider.Factory
    }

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

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.homeUiState.collect { state ->
                    when (state) {
                        is HomeUiState.Content -> {
                            val itemForAdapter = NoteGrouper.groupNotes(state.groupedNotes)
                            adapter.submitList(itemForAdapter)
                        }

                        is HomeUiState.Empty -> {
                            adapter.submitList(emptyList())
                        }
                    }
                }
            }
        }

        val onNoteReadChanged = { updatedNote: Note ->
            viewModel.handleEvent(HomeUiEvent.OnChangeReadStatus(updatedNote))
        }

        val delegates = listOf(
            DateHeaderDelegate(),
            ImportantNoteDelegate(onNoteReadChanged),
            NoteStackDelegate(onNoteReadChanged)
        )

        adapter = DelegatingAdapter(delegates)
        recyclerView.adapter = adapter
    }
}