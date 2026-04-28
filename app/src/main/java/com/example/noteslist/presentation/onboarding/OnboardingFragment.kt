package com.example.noteslist.presentation.onboarding

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.navigation.navOptions
import com.example.noteslist.R
import com.example.noteslist.di.AppViewModelProvider
import kotlinx.coroutines.launch

class OnboardingFragment : Fragment() {

    private val viewModel: OnboardingViewModel by viewModels { AppViewModelProvider.Factory }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(
                ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
            )
            setContent {
                OnboardingScreen(
                    onContinueClick = { viewModel.handleEvent(OnboardingEvent.SaveAppEntry) }
                )
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiEvent.collect {
                    findNavController().navigate(
                        R.id.homeFragment,
                        null,
                        navOptions {
                            popUpTo(R.id.onboardingFragment) { inclusive = true }
                        }
                    )
                }
            }
        }
    }
}