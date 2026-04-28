package com.example.noteslist.presentation.onboarding

sealed interface OnboardingEvent {
    data object SaveAppEntry: OnboardingEvent
}