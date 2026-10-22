package ru.mks14.playlistmaker

import android.app.Application
import androidx.lifecycle.viewmodel.compose.viewModel
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.core.module.dsl.viewModel
import ru.mks14.playlistmaker.data.TrackRepositoryImpl
import ru.mks14.playlistmaker.data.di.repositoryModule
import ru.mks14.playlistmaker.data.network.RetrofitNetworkClient
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.presentation.SearchViewModel

class PlayListApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            val viewModelModule = module {
                viewModel {
                    SearchViewModel(get())
                }
            }

            modules(repositoryModule, viewModelModule)
        }
    }

}