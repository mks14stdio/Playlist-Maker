package ru.mks14.playlistmaker

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import ru.mks14.playlistmaker.data.di.dataStoreModule
import ru.mks14.playlistmaker.data.di.databaseModule
import ru.mks14.playlistmaker.data.di.networkModule
import ru.mks14.playlistmaker.data.di.repositoryModule
import ru.mks14.playlistmaker.presentation.favorite.FavoriteViewModel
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
            androidContext(this@PlayListApplication)
            val viewModelModule = module {
                viewModel { SearchViewModel(get(), get()) }
                viewModel { PlaylistCreateViewModel(androidContext(),get()) }
                viewModel { PlaylistsViewModel(get()) }
                viewModel { (trackId: Long) ->
                    TrackDetailViewModel(trackId, get(), get()) }
                viewModel { AppSettingsViewModel(get()) }
                viewModel {
                    FavoriteViewModel(get())
                }
                viewModel { (playlistId: Long) ->
                    PlaylistDetailViewModel(playlistId, get(), get())
                }
            }

            modules(networkModule, repositoryModule, dataStoreModule, databaseModule, viewModelModule)
        }
    }

}