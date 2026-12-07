package ru.mks14.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getDarkModeState(): Flow<Boolean>
    suspend fun setDarkMode(darkMode: Boolean)
}