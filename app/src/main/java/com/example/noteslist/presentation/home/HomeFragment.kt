package com.example.noteslist.presentation.home

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.navOptions
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.MainActivity
import com.example.noteslist.NotesApplication
import com.example.noteslist.R
import com.example.noteslist.databinding.FragmentHomeBinding
import com.example.noteslist.domain.model.Note
import com.example.noteslist.presentation.details.DetailsFragment
import com.example.noteslist.presentation.recycler.DateHeaderDelegate
import com.example.noteslist.presentation.recycler.DelegatingAdapter
import com.example.noteslist.presentation.recycler.ImportantNoteDelegate
import com.example.noteslist.presentation.recycler.NoteStackDelegate
import com.example.noteslist.presentation.recycler.utils.NoteGrouper
import kotlinx.coroutines.launch
import javax.inject.Inject

class HomeFragment : Fragment() {

    @Inject
    lateinit var viewModelFactory: ViewModelProvider.Factory

    private val viewModel by viewModels<HomeViewModel> { viewModelFactory }
    private lateinit var adapter: DelegatingAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return FragmentHomeBinding.inflate(inflater, container, false).root
    }

    override fun onAttach(context: Context) {
        (requireContext().applicationContext as NotesApplication)
            .appComponent
            .homeComponent()
            .create()
            .inject(this)
        super.onAttach(context)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val binding = FragmentHomeBinding.bind(view)
        setupRecyclerView(binding)

        binding.fabAddNote.setOnClickListener {
            val mainActivity = activity as? MainActivity
            val mainBinding = mainActivity?.binding

            if (mainBinding?.detailContainer != null) {
                mainActivity.supportFragmentManager.beginTransaction()
                    .replace(R.id.detail_container, DetailsFragment::class.java, null)
                    .commit()
            } else {
                findNavController().navigate(R.id.action_homeFragment_to_detailsFragment)
            }
        }

        binding.recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    binding.fabAddNote.show()
                }
            }

            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                if (dy > 10) {
                    binding.fabAddNote.hide()
                }
                else if (dy <= -10) {
                    binding.fabAddNote.hide()
                }
            }
        })

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.homeUiState.collect { state ->
                    when (state) {
                        is HomeUiState.Content -> {
                            val items = NoteGrouper.groupNotes(state.groupedNotes)
                            adapter.submitList(items)
                        }
                        is HomeUiState.Empty -> adapter.submitList(emptyList())
                    }
                }
            }
        }
    }

    private fun setupRecyclerView(binding: FragmentHomeBinding) {
        val onNoteReadStatus = { note: Note ->
            viewModel.handleEvent(HomeUiEvent.OnChangeReadStatus(note))
        }

        val onNoteClick = { noteId: Int ->
            val mainActivity = activity as? MainActivity

            val openNext = {
                val bundle = bundleOf("noteId" to noteId.toString())
                if (mainActivity?.binding?.detailContainer != null) {
                    mainActivity.supportFragmentManager.beginTransaction()
                        .replace(R.id.detail_container, DetailsFragment::class.java, bundle)
                        .commit()
                } else {
                    findNavController().navigate(R.id.detailsFragment, bundle, navOptions {
                        popUpTo(R.id.homeFragment) { inclusive = false }
                    })
                }
                Unit
            }
            mainActivity?.handleBackNavigation(onAfterClose = openNext)
            Unit
        }

        val delegates = listOf(
            DateHeaderDelegate(),
            ImportantNoteDelegate(onNoteReadStatus, onNoteClick),
            NoteStackDelegate(onNoteReadStatus, onNoteClick)
        )

        adapter = DelegatingAdapter(delegates)
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }
}