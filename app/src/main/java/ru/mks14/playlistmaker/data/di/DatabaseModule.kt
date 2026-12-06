package ru.mks14.playlistmaker.data.di

import androidx.room.Room
import org.koin.dsl.module
import ru.mks14.playlistmaker.data.local.AppDataBase

val databaseModule = module {

    single {
        Room.databaseBuilder(
            get(),
            AppDataBase::class.java,
            "playlist_maker.db"
        ).build()
    }

    single {
        get<AppDataBase>().trackDao()
    }

    single {
        get<AppDataBase>().playlistDao()
    }

}