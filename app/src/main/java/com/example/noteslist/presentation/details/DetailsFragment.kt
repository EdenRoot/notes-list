package com.example.noteslist.presentation.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.noteslist.MainActivity
import com.example.noteslist.di.AppViewModelProvider

class DetailsFragment : Fragment() {

    private val viewModel: DetailsViewModel by viewModels { AppViewModelProvider.Factory }

    fun isContentChanged(): Boolean = viewModel.isChanged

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
                    onSaveButtonClick = { onSuccess -> viewModel.handleEvent(DetailsUiEvent.OnSaveClicked(onSuccess)) },
                    onDeleteButtonClick = {
                        viewModel.handleEvent(DetailsUiEvent.OnDeleteClicked)
                        (activity as? MainActivity)?.closeDetails()
                    },
                    navigateToHomeScreen = { (activity as? MainActivity)?.handleBackNavigation() },
                )
            }
        }
    }
}