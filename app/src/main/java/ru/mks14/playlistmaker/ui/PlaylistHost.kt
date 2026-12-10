package ru.mks14.playlistmaker.ui

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import ru.mks14.playlistmaker.presentation.favorite.FavoriteScreen
import ru.mks14.playlistmaker.presentation.main.MainMenuScreen
import ru.mks14.playlistmaker.presentation.playlist.PlaylistCreateScreen
import ru.mks14.playlistmaker.presentation.playlist.PlaylistDetailScreen
import ru.mks14.playlistmaker.presentation.playlist.PlaylistScreen
import ru.mks14.playlistmaker.presentation.search.SearchScreen
import ru.mks14.playlistmaker.presentation.search.TrackDetailScreen
import ru.mks14.playlistmaker.presentation.settings.AppSettingsViewModel
import ru.mks14.playlistmaker.presentation.settings.SettingsScreen

sealed interface Screens {
    @Serializable
    object Main : Screens

    @Serializable
    object Search : Screens

    @Serializable
    object Settings : Screens

    @Serializable
    object Favorite : Screens

    @Serializable
    object Playlist : Screens

    @Serializable
    object PlaylistCreate : Screens

    @Serializable
    data class PlaylistDetail(val playlistId: Long) : Screens

    @Serializable
    data class DetailScreen(val trackId: Long) : Screens
}


@Composable
fun PlaylistHost(
    navController: NavHostController,
    appSettingsViewModel: AppSettingsViewModel
) {
    NavHost(
        navController, startDestination = Screens.Main,

        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Start,
                animationSpec = tween(300)
            )
        },
        exitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Start,
                animationSpec = tween(300)
            )
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.End,
                animationSpec = tween(300)
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.End,
                animationSpec = tween(300)
            )
        }) {
        composable<Screens.Main> {
            MainMenuScreen(
                {
                    navController.navigate(Screens.Search)
                },
                {
                    navController.navigate(Screens.Settings)
                },
                {
                    navController.navigate(Screens.Playlist)
                },
                {
                    navController.navigate(Screens.Favorite)
                }
            )
        }
        composable<Screens.PlaylistDetail> { navBackStackEntry ->
            val args = navBackStackEntry.toRoute<Screens.PlaylistDetail>()
            PlaylistDetailScreen(
                playlistId = args.playlistId,
                onBack = { navController.popBackStack() },
                onTrackClick = { track ->
                    navController.navigate(Screens.DetailScreen(track.id))
                }
            )
        }

        composable<Screens.Playlist> {
            PlaylistScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNewPlaylist = {
                    navController.navigate(Screens.PlaylistCreate)
                },
                onPlaylistClick = { playlist ->
                    navController.navigate(Screens.PlaylistDetail(playlist.id))
                }
            )
        }

        composable<Screens.PlaylistCreate> {
            PlaylistCreateScreen { navController.popBackStack() }
        }

        composable<Screens.DetailScreen> { navBackStackEntry ->
            val detailScreen = navBackStackEntry.toRoute<Screens.DetailScreen>()
            TrackDetailScreen(
                trackId = detailScreen.trackId,
                onBack = { navController.popBackStack() }
            )
        }

        composable<Screens.Favorite> {
            FavoriteScreen(onBack = { navController.popBackStack() }) { track ->
                navController.navigate(
                    Screens.DetailScreen(track.id)
                )
            }
        }

        composable<Screens.Search> {
            SearchScreen(
                onDetailScreen = { track ->
                    navController.navigate(Screens.DetailScreen(track))
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Screens.Settings> {
            SettingsScreen(appSettingsViewModel) {
                navController.popBackStack()
            }
        }
    }
}