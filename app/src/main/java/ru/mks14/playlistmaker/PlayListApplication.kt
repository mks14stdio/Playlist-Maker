package ru.mks14.playlistmaker

import android.app.Application
import org.koin.core.context.startKoin
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel
import ru.mks14.playlistmaker.data.SearchHistoryRepositoryImpl
import ru.mks14.playlistmaker.data.di.repositoryModule
import ru.mks14.playlistmaker.presentation.search.SearchViewModel

class PlayListApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            val viewModelModule = module {
                viewModel {
                    SearchViewModel(get(), SearchHistoryRepositoryImpl())
                }
            }

            modules(repositoryModule, viewModelModule)
        }
    }

}