package ru.mks14.playlistmaker.data.di

import org.koin.dsl.module
import ru.mks14.playlistmaker.data.TrackRepositoryImpl
import ru.mks14.playlistmaker.data.network.NetworkClient
import ru.mks14.playlistmaker.data.network.RetrofitNetworkClient
import ru.mks14.playlistmaker.domain.api.TrackRepository

val repositoryModule = module {
    factory<NetworkClient>{
        RetrofitNetworkClient()
    }

    factory<TrackRepository> {
        TrackRepositoryImpl(get())
    }
}