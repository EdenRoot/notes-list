package com.example.noteslist

import androidx.lifecycle.ViewModel
import com.example.noteslist.domain.usecase.IsOnboardingShownUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first

class MainViewModel(
    private val isOnboardingShownUseCase: IsOnboardingShownUseCase
) : ViewModel() {
    suspend fun getStartDestination(): Int {
        val appEntry = isOnboardingShownUseCase.execute().first()
        return if (appEntry) {
            R.id.homeFragment
        } else {
            R.id.onboardingFragment
        }
    }
}