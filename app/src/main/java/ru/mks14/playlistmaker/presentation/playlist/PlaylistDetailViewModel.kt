package ru.mks14.playlistmaker.presentation.playlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository
import ru.mks14.playlistmaker.domain.model.Playlist

sealed interface DetailScreenState {
    object Loading : DetailScreenState
    data class Success(val playlist: Playlist) : DetailScreenState
    object NotFound : DetailScreenState
}


class PlaylistDetailViewModel(
    playlistId: Long,
    playlistsRepository: PlaylistsRepository
) : ViewModel() {

    val playlist: StateFlow<DetailScreenState> = playlistsRepository.getPlaylist(playlistId)
        .map {
            it?.let {
                DetailScreenState.Success(it)
            } ?: DetailScreenState.NotFound
        }
        .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DetailScreenState.Loading
        )
}