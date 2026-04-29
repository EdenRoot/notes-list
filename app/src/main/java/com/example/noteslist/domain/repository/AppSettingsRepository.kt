package com.example.noteslist.domain.repository

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

interface AppSettingsRepository {

    fun isOnboardingShown(): Flow<Boolean>
    suspend fun setOnboardingShown(): Preferences

    fun isHomeShimmerShown(): Flow<Boolean>
    suspend fun setHomeShimmerShown(): Preferences

    fun readStackSpacing(): Flow<Int>

    suspend fun saveStackSpacing(value: Int): Preferences

    fun readStackMaxVisible(): Flow<Int>

    suspend fun saveStackMaxVisible(value: Int): Preferences
}