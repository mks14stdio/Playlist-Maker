package ru.mks14.playlistmaker.presentation.playlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository
import ru.mks14.playlistmaker.domain.model.Playlist

class PlaylistDetailViewModel(
    playlistId: Long,
    playlistsRepository: PlaylistsRepository
) : ViewModel() {

    val playlist: StateFlow<Playlist?> = playlistsRepository.getPlaylist(playlistId).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = null
    )
}