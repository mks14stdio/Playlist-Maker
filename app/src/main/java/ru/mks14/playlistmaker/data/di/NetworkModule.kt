package ru.mks14.playlistmaker.data.di

import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import ru.mks14.playlistmaker.data.network.ITunesApi
import ru.mks14.playlistmaker.data.network.NetworkClient
import ru.mks14.playlistmaker.data.network.RetrofitNetworkClient


val networkModule = module {

    single {
        get<Retrofit>().create<ITunesApi>()
    }

    single<NetworkClient> {
        RetrofitNetworkClient(get())
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://itunes.apple.com")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}