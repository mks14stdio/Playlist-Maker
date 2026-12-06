package ru.mks14.playlistmaker.presentation.playlist

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository
import ru.mks14.playlistmaker.domain.model.Playlist

class PlaylistsViewModel(
    playlistsRepository: PlaylistsRepository,
) : ViewModel() {
    val playlists: Flow<List<Playlist>> = playlistsRepository.getAllPlaylists()
}