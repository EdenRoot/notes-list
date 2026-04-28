package com.example.noteslist.data.source.storage

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

class AppSettingsDataSourceImpl(
    private val dataStoreManager: DataStoreManager
) : AppSettingsDataSource {
    override fun isOnboardingShown(): Flow<Boolean> =
        dataStoreManager.readOnboardingStatus()

    override suspend fun setOnboardingShown() =
        dataStoreManager.saveOnboardingStatus()
}