package com.example.noteslist.presentation.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.noteslist.databinding.FragmentSettingsBottomSheetBinding
import com.example.noteslist.di.AppViewModelProvider
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.launch

class SettingsBottomSheetFragment : BottomSheetDialogFragment() {

    private val viewModel: SettingsViewModel by viewModels { AppViewModelProvider.Factory }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return FragmentSettingsBottomSheetBinding.inflate(inflater, container, false).root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentSettingsBottomSheetBinding.bind(view)

        binding.sliderStackSpacing.addOnChangeListener { _, value, fromUser ->
            binding.tvStackSpacingValue.text = value.toInt().toString()
            if (fromUser) {
                viewModel.handleEvent(SettingsUiEvent.OnStackSpacingChanged(value.toInt()))
            }
        }

        binding.sliderStackMaxVisible.addOnChangeListener { _, value, fromUser ->
            binding.tvStackMaxVisibleValue.text = value.toInt().toString()
            if (fromUser) {
                viewModel.handleEvent(SettingsUiEvent.OnStackMaxVisibleChanged(value.toInt()))
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    binding.sliderStackSpacing.value = state.stackSpacing.toFloat()
                    binding.sliderStackMaxVisible.value = state.stackMaxVisible.toFloat()

                    binding.tvStackSpacingValue.text = state.stackSpacing.toString()
                    binding.tvStackMaxVisibleValue.text = state.stackMaxVisible.toString()
                }
            }
        }
    }
}