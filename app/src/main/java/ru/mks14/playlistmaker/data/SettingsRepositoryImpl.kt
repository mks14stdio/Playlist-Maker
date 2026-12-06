package ru.mks14.playlistmaker.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.mks14.playlistmaker.domain.api.SettingsRepository

private val preferencesKey = booleanPreferencesKey("isDarkMode")


class SettingsRepositoryImpl(
    private val dataStore: DataStore<Preferences>,
) : SettingsRepository {
    override fun getDarkModeState(): Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[preferencesKey] ?: false
    }

    override suspend fun setDarkMode(darkMode: Boolean) {
        dataStore.updateData { preferences ->
            preferences.toMutablePreferences().apply {
                this[preferencesKey] = darkMode
            }
        }
    }
}