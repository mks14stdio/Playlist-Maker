package ru.mks14.playlistmaker.ui

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import ru.mks14.playlistmaker.presentation.main.MainMenuScreen
import ru.mks14.playlistmaker.presentation.search.SearchScreen
import ru.mks14.playlistmaker.presentation.settings.AppSettingsViewModel
import ru.mks14.playlistmaker.presentation.settings.SettingsScreen

@Serializable
enum class Screen {
    Main,
    Search,
    Settings,
    Empty
}


@Composable
fun PlaylistHost(
    navController: NavHostController,
    appSettingsViewModel: AppSettingsViewModel
) {
    NavHost(
        navController, startDestination = Screen.Main.name,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }) {
        composable(Screen.Main.name) {
            MainMenuScreen(
                {
                    navController.navigate(Screen.Search.name)
                },
                {
                    navController.navigate(Screen.Settings.name)
                },
                {
                    navController.navigate(Screen.Empty.name)
                },
                {
                    navController.navigate(Screen.Empty.name)
                }
            )
        }

        composable(Screen.Empty.name) {  }

        composable(Screen.Search.name) {
            SearchScreen( {}, {
                navController.popBackStack()
            })
        }

        composable(Screen.Settings.name) {
            SettingsScreen(appSettingsViewModel) {
                navController.popBackStack()
            }
        }
    }}