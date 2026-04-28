package com.example.noteslist.domain.repository

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

interface AppSettingsRepository {

    fun isOnboardingShown(): Flow<Boolean>
    suspend fun setOnboardingShown(): Preferences

    fun isHomeShimmerShown(): Flow<Boolean>
    suspend fun setHomeShimmerShown(): Preferences
}