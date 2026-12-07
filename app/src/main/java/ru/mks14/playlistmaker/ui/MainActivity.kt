package ru.mks14.playlistmaker.ui

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import org.koin.androidx.viewmodel.ext.android.viewModel
import ru.mks14.playlistmaker.presentation.settings.AppSettingsViewModel
import ru.mks14.playlistmaker.ui.theme.PlaylistTheme


class MainActivity : ComponentActivity() {

    private val appSettingsViewModel: AppSettingsViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                Color.TRANSPARENT,
                Color.TRANSPARENT
            )
        )


        setContent {
            val isDarkState by appSettingsViewModel.isDarkMode.collectAsStateWithLifecycle()

            val navController = rememberNavController()
            PlaylistTheme(isDarkState) {
                PlaylistHost(navController, appSettingsViewModel)

        }}
    }
}
