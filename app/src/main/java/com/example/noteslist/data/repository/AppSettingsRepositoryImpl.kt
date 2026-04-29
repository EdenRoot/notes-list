package com.example.noteslist.data.repository

import androidx.datastore.preferences.core.Preferences
import com.example.noteslist.data.source.storage.AppSettingsDataSource
import com.example.noteslist.domain.repository.AppSettingsRepository
import kotlinx.coroutines.flow.Flow

class AppSettingsRepositoryImpl(
    private val appSettingsDataSource: AppSettingsDataSource
) : AppSettingsRepository {
    override fun isOnboardingShown(): Flow<Boolean> =
        appSettingsDataSource.isOnboardingShown()

    override suspend fun setOnboardingShown(): Preferences =
        appSettingsDataSource.setOnboardingShown()

    override fun isHomeShimmerShown(): Flow<Boolean> =
        appSettingsDataSource.isHomeShimmerShown()

    override suspend fun setHomeShimmerShown(): Preferences =
        appSettingsDataSource.setHomeShimmerShown()

    override fun readStackSpacing(): Flow<Int> =
        appSettingsDataSource.readStackSpacing()

    override suspend fun saveStackSpacing(value: Int): Preferences =
        appSettingsDataSource.saveStackSpacing(value)

    override fun readStackMaxVisible(): Flow<Int> =
        appSettingsDataSource.readStackMaxVisible()

    override suspend fun saveStackMaxVisible(value: Int): Preferences =
        appSettingsDataSource.saveStackMaxVisible(value)
}