package com.example.noteslist.presentation.home

import android.os.Bundle
import android.os.SystemClock
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import androidx.appcompat.widget.SearchView
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.navOptions
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.MainActivity
import com.example.noteslist.R
import com.example.noteslist.databinding.FragmentHomeBinding
import com.example.noteslist.di.AppViewModelProvider
import com.example.noteslist.domain.model.Note
import com.example.noteslist.presentation.details.DetailsFragment
import com.example.noteslist.presentation.recycler.DateHeaderDelegate
import com.example.noteslist.presentation.recycler.DelegatingAdapter
import com.example.noteslist.presentation.recycler.ImportantNoteDelegate
import com.example.noteslist.presentation.recycler.NoteStackDelegate
import com.example.noteslist.presentation.recycler.utils.NoteGrouper
import com.example.noteslist.presentation.settings.SettingsBottomSheetFragment
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private val viewModel: HomeViewModel by viewModels { AppViewModelProvider.Factory }
    private lateinit var adapter: DelegatingAdapter

    private var loadingStartedAt = 0L
    private var revealJob: Job? = null

    private var currentStackSpacingDp = 0
    private var currentStackMaxVisible = 1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return FragmentHomeBinding.inflate(inflater, container, false).root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val binding = FragmentHomeBinding.bind(view)
        setupRecyclerView(binding)
        setupSearch(binding)
        observeStackSettings()
        setupSettings(binding)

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

                val searchItem = binding.topAppBar.menu.findItem(R.id.action_search)
                if (newState == RecyclerView.SCROLL_STATE_IDLE && !searchItem.isActionViewExpanded) {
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
                combine(
                    viewModel.homeUiState,
                    viewModel.shouldShowShimmer
                ) { uiState, shouldShowShimmer ->
                    uiState to shouldShowShimmer
                }.collect { (state, shouldShowShimmer) ->
                    when (state) {
                        HomeUiState.Loading -> {
                            if (shouldShowShimmer) {
                                showLoading(binding)
                            }
                        }

                        is HomeUiState.Content -> {
                            val items = NoteGrouper.groupNotes(state.groupedNotes)
                            showContentWithMinDelay(
                                binding = binding,
                                shouldShowShimmer = shouldShowShimmer
                            ) {
                                adapter.submitList(items)
                            }
                        }

                        HomeUiState.Empty -> {
                            showContentWithMinDelay(
                                binding = binding,
                                shouldShowShimmer = shouldShowShimmer
                            ) {
                                adapter.submitList(emptyList())
                            }
                        }
                    }
                }
            }
        }
    }

    private fun observeStackSettings() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.stackSettings.collect { settings ->
                    val changed =
                        settings.spacingDp != currentStackSpacingDp ||
                                settings.maxVisible != currentStackMaxVisible

                    currentStackSpacingDp = settings.spacingDp
                    currentStackMaxVisible = settings.maxVisible

                    if (changed && ::adapter.isInitialized) {
                        adapter.notifyDataSetChanged()
                    }
                }
            }
        }
    }

    private fun showLoading(binding: FragmentHomeBinding) {
        revealJob?.cancel()
        loadingStartedAt = currentTimeMs()

        binding.recyclerView.isVisible = false
        binding.fabAddNote.isVisible = false
        binding.shimmerContainer.isVisible = true
        binding.shimmerContainer.startShimmer()
    }

    private fun showContentWithMinDelay(
        binding: FragmentHomeBinding,
        shouldShowShimmer: Boolean,
        onShowContent: () -> Unit
    ) {
        revealJob?.cancel()

        if (!shouldShowShimmer) {
            onShowContent()
            binding.shimmerContainer.stopShimmer()
            binding.shimmerContainer.isVisible = false
            binding.recyclerView.isVisible = true
            binding.fabAddNote.isVisible = true
            return
        }

        val elapsed = currentTimeMs() - loadingStartedAt
        val remaining = (500L - elapsed).coerceAtLeast(0L)

        revealJob = viewLifecycleOwner.lifecycleScope.launch {
            delay(remaining)
            onShowContent()
            binding.shimmerContainer.stopShimmer()
            binding.shimmerContainer.isVisible = false
            binding.recyclerView.isVisible = true
            binding.fabAddNote.isVisible = true

            viewModel.markHomeShimmerShown()
        }
    }

    private fun currentTimeMs(): Long = SystemClock.elapsedRealtime()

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
            NoteStackDelegate(
                onNoteReadChanged = onNoteReadStatus,
                onNoteClick = onNoteClick,
                stackSpacingProvider = { currentStackSpacingDp },
                stackMaxVisibleProvider = { currentStackMaxVisible }
            )
        )

        adapter = DelegatingAdapter(delegates)
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun setupSearch(binding: FragmentHomeBinding) {
        val menuItem = binding.topAppBar.menu.findItem(R.id.action_search)
        val searchView = menuItem.actionView as SearchView

        searchView.queryHint = getString(R.string.search_by_title)

        val imm = requireContext().getSystemService(InputMethodManager::class.java)

        menuItem.setOnActionExpandListener(object : MenuItem.OnActionExpandListener {
            override fun onMenuItemActionExpand(item: MenuItem): Boolean {
                binding.fabAddNote.hide()
                searchView.post {
                    searchView.requestFocus()
                    imm?.showSoftInput(searchView, InputMethodManager.SHOW_IMPLICIT)
                }
                return true
            }

            override fun onMenuItemActionCollapse(item: MenuItem): Boolean {
                viewModel.onSearchQueryChanged("")
                binding.fabAddNote.show()
                imm?.hideSoftInputFromWindow(searchView.windowToken, 0)
                return true
            }
        })

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                searchView.clearFocus()
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.onSearchQueryChanged(newText.orEmpty())
                return true
            }
        })
    }

    private fun setupSettings(binding: FragmentHomeBinding) {
        binding.topAppBar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_settings -> {
                    SettingsBottomSheetFragment()
                        .show(parentFragmentManager, "settings")
                    true
                }
                else -> false
            }
        }
    }
}