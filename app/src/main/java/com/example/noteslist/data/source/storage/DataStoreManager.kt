package com.example.noteslist.data.source.storage

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

class DataStoreManager(
    private val dataStore: DataStore<Preferences>
) {
    suspend fun saveOnboardingStatus() = dataStore.edit { preferences ->
        preferences[PreferencesKeys.IS_ONBOARDING_SHOWN] = true
    }

    fun readOnboardingStatus(): Flow<Boolean> = dataStore.data
        .catch { exception -> handleException(exception) }
        .map { preferences -> preferences[PreferencesKeys.IS_ONBOARDING_SHOWN] ?: false }

    suspend fun saveHomeShimmerStatus() = dataStore.edit { preferences ->
        preferences[PreferencesKeys.IS_HOME_SHIMMER_SHOWN] = true
    }

    fun readHomeShimmerStatus(): Flow<Boolean> = dataStore.data
        .catch { exception -> handleException(exception) }
        .map { preferences -> preferences[PreferencesKeys.IS_HOME_SHIMMER_SHOWN] ?: false }

    suspend fun saveStackSpacing(value: Int) = dataStore.edit { preferences ->
        preferences[PreferencesKeys.STACK_SPACING] = value
    }
    fun readStackSpacing(): Flow<Int> = dataStore.data
        .catch { exception -> handleException(exception) }
        .map { preferences -> preferences[PreferencesKeys.STACK_SPACING] ?: 40 }
    suspend fun saveStackMaxVisible(value: Int) = dataStore.edit { preferences ->
        preferences[PreferencesKeys.STACK_MAX_VISIBLE] = value
    }
    fun readStackMaxVisible(): Flow<Int> = dataStore.data
        .catch { exception -> handleException(exception) }
        .map { preferences -> preferences[PreferencesKeys.STACK_MAX_VISIBLE] ?: 3 }

    private suspend fun FlowCollector<Preferences>.handleException(exception: Throwable) {
        if (exception is IOException) {
            Log.e(TAG, "Error reading preferences.", exception)
            emit(emptyPreferences())
        } else {
            throw exception
        }
    }

    private object PreferencesKeys {
        val IS_ONBOARDING_SHOWN = booleanPreferencesKey("is_onboarding_shown")
        val IS_HOME_SHIMMER_SHOWN = booleanPreferencesKey("is_home_shimmer_shown")
        val STACK_SPACING = intPreferencesKey("stack_spacing")
        val STACK_MAX_VISIBLE = intPreferencesKey("stack_max_visible")
    }

    private companion object {
        const val TAG = "DataStoreManager"
    }
}