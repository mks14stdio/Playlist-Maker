package ru.mks14.playlistmaker.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.mks14.playlistmaker.domain.api.SettingsRepository

class AppSettingsViewModel(
    private val settingsRepository: SettingsRepository
) : ViewModel() {
    val isDarkMode = settingsRepository.getDarkModeState()
        .distinctUntilChanged()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    fun switchDarkMode(isDark: Boolean) =
        viewModelScope.launch(Dispatchers.IO) {
            settingsRepository.setDarkMode(isDark)
        }
}