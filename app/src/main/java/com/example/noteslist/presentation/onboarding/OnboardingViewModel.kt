package com.example.noteslist.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.noteslist.domain.usecase.SetOnboardingShownUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class OnboardingViewModel(
    val setOnboardingShownUseCase: SetOnboardingShownUseCase
) : ViewModel() {

    private val _uiEvent = MutableSharedFlow<OnboardingEffect>()
    val uiEvent = _uiEvent.asSharedFlow()

    fun handleEvent(event: OnboardingEvent) {
        when (event) {
            is OnboardingEvent.SaveAppEntry -> saveUserEntry()
        }
    }

    private fun saveUserEntry() {
        viewModelScope.launch {
            setOnboardingShownUseCase.execute()
            _uiEvent.emit(OnboardingEffect.NavigateToHome)
        }
    }
}

