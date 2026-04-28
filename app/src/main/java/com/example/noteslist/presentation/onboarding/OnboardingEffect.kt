package com.example.noteslist.presentation.onboarding

sealed interface OnboardingEffect {
    data object NavigateToHome : OnboardingEffect
}