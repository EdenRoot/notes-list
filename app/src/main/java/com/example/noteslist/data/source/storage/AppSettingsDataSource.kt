package com.example.noteslist.data.source.storage

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

interface AppSettingsDataSource {

    fun isOnboardingShown(): Flow<Boolean>
    suspend fun setOnboardingShown(): Preferences

    fun isHomeShimmerShown(): Flow<Boolean>
    suspend fun setHomeShimmerShown(): Preferences
}