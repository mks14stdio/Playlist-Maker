package ru.mks14.playlistmaker.presentation.playlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository
import ru.mks14.playlistmaker.domain.model.Playlist

sealed interface PlaylistScreenState {
    object Loading : PlaylistScreenState
    data class Success(val playlists: List<Playlist>) : PlaylistScreenState
}

class PlaylistsViewModel(
    playlistsRepository: PlaylistsRepository,
) : ViewModel() {
    val playlists: StateFlow<PlaylistScreenState> = playlistsRepository.getAllPlaylists().map {
        PlaylistScreenState.Success(it)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = PlaylistScreenState.Loading
    )
}