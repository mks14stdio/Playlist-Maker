package ru.mks14.playlistmaker

import android.app.Application
import org.koin.core.context.startKoin
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel
import ru.mks14.playlistmaker.data.di.networkModule
import ru.mks14.playlistmaker.data.di.repositoryModule
import ru.mks14.playlistmaker.presentation.playlist.PlaylistCreateViewModel
import ru.mks14.playlistmaker.presentation.playlist.PlaylistDetailViewModel
import ru.mks14.playlistmaker.presentation.playlist.PlaylistsViewModel
import ru.mks14.playlistmaker.presentation.search.SearchViewModel
import ru.mks14.playlistmaker.presentation.search.TrackDetailViewModel
import ru.mks14.playlistmaker.presentation.settings.AppSettingsViewModel

class PlayListApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            val viewModelModule = module {
                viewModel { SearchViewModel(get(), get()) }
                viewModel { PlaylistCreateViewModel(get()) }
                viewModel { PlaylistsViewModel(get(), get()) }
                viewModel { (trackId: Long) ->
                    TrackDetailViewModel(trackId, get(), get()) }
                viewModel { AppSettingsViewModel() }
                viewModel { (playlistId: Long) ->
                    PlaylistDetailViewModel(playlistId, get())
                }
            }

            modules(networkModule, repositoryModule, viewModelModule)
        }
    }

}