package com.example.noteslist.presentation.details

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.noteslist.MainActivity
import com.example.noteslist.NotesApplication
import javax.inject.Inject

class DetailsFragment : Fragment() {


    @Inject
    lateinit var viewModelFactory: ViewModelProvider.Factory

    private val viewModel by viewModels<DetailsViewModel> { viewModelFactory }

    fun isContentChanged(): Boolean = viewModel.isChanged

    override fun onAttach(context: Context) {
        (requireContext().applicationContext as NotesApplication)
            .appComponent
            .detailsComponent()
            .create()
            .inject(this)
        super.onAttach(context)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                DetailsScreen(
                    uiState = uiState,
                    onTitleChanged = { viewModel.handleEvent(DetailsUiEvent.OnTitleChanged(it)) },
                    onTextNoteChanged = { viewModel.handleEvent(DetailsUiEvent.OnTextNoteChanged(it)) },
                    onImportantChanged = { viewModel.handleEvent(DetailsUiEvent.OnChangeImportantStatus(it)) },
                    onSaveButtonClick = { viewModel.handleEvent(DetailsUiEvent.OnSaveClicked) },
                    onDeleteButtonClick = { viewModel.handleEvent(DetailsUiEvent.OnDeleteClicked) },
                    navigateToHomeScreen = { (activity as? MainActivity)?.handleBackNavigation() },
                    closeDetailsScreen = { (activity as? MainActivity)?.closeDetails() }
                )
            }
        }
    }
}