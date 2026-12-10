package ru.mks14.playlistmaker.data.di

import org.koin.core.qualifier.named
import org.koin.dsl.module
import ru.mks14.playlistmaker.data.PlaylistsRepositoryImpl
import ru.mks14.playlistmaker.data.SearchHistoryRepositoryImpl
import ru.mks14.playlistmaker.data.SettingsRepositoryImpl
import ru.mks14.playlistmaker.data.TrackRepositoryImpl
import ru.mks14.playlistmaker.data.local.AppDataBase
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository
import ru.mks14.playlistmaker.domain.api.SearchHistoryRepository
import ru.mks14.playlistmaker.domain.api.SettingsRepository
import ru.mks14.playlistmaker.domain.api.TrackRepository

val repositoryModule = module {

    single<PlaylistsRepository> {
        PlaylistsRepositoryImpl(get())
    }

    single<SettingsRepository> {
        SettingsRepositoryImpl(get(named(SETTINGS_DATASTORE)))
    }

    single<SearchHistoryRepository> {
        SearchHistoryRepositoryImpl(get(named(WORD_DATASTORE)))
    }

    single<TrackRepository> {
        TrackRepositoryImpl(get<AppDataBase>(), get(),get(), get())
    }
}