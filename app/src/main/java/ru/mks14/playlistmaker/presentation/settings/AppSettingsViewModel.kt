package ru.mks14.playlistmaker.presentation.settings

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppSettingsViewModel : ViewModel() {
    private val _isDarkMode = MutableStateFlow<Boolean>(false);
    val isDarkMode = _isDarkMode.asStateFlow()

    fun switchDarkMode(isDark: Boolean) {
        _isDarkMode.value = isDark
    }
}