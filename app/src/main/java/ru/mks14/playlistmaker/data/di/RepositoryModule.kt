package ru.mks14.playlistmaker.data.di

import org.koin.dsl.module
import ru.mks14.playlistmaker.data.DatabaseMock
import ru.mks14.playlistmaker.data.PlaylistsRepositoryImpl
import ru.mks14.playlistmaker.data.SearchHistoryRepositoryImpl
import ru.mks14.playlistmaker.data.TrackRepositoryImpl
import ru.mks14.playlistmaker.data.network.NetworkClient
import ru.mks14.playlistmaker.data.network.RetrofitNetworkClient
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository
import ru.mks14.playlistmaker.domain.api.SearchHistoryRepository
import ru.mks14.playlistmaker.domain.api.TrackRepository

val repositoryModule = module {
    single<NetworkClient>{
        RetrofitNetworkClient()
    }

    single<DatabaseMock> {
        DatabaseMock()
    }

    single<PlaylistsRepository> {
        PlaylistsRepositoryImpl(get())
    }

    single<SearchHistoryRepository> {
        SearchHistoryRepositoryImpl()
    }

    single<TrackRepository> {
        TrackRepositoryImpl(get())
    }
}