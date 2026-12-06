package ru.mks14.playlistmaker.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import ru.mks14.playlistmaker.domain.api.SettingsRepository

private val preferencesKey = booleanPreferencesKey("isDarkMode")


class SettingsRepositoryImpl(
    private val dataStore: DataStore<Preferences>,
    private val coroutineScope: CoroutineScope = CoroutineScope(CoroutineName("settings-preferences") + SupervisorJob())
) : SettingsRepository {
    override fun getDarkModeState(): Flow<Boolean> = dataStore.data.map {
        preferences ->
        preferences[preferencesKey] ?: false
    }

    override suspend fun setDarkMode(darkMode: Boolean) {
        coroutineScope.launch {
            dataStore.updateData {
                preferences ->
                preferences.toMutablePreferences().apply {
                    this[preferencesKey] = darkMode
                }
            }
        }
    }
}