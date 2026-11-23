package ru.mks14.playlistmaker.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Playlist
import ru.mks14.playlistmaker.domain.model.Track

class TrackDetailViewModel(
    val trackId: Long,
    private val trackRepository: TrackRepository,
    private val playlistsRepository: PlaylistsRepository
) : ViewModel() {


    val playlists: Flow<List<Playlist>> = playlistsRepository.getAllPlaylists()
    val track: StateFlow<Track?> = trackRepository.getTrackById(id = trackId).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = null
    )



    fun toggleFavorite(track: Track, isFavorite: Boolean) {
        viewModelScope.launch(Dispatchers.IO) {
            trackRepository.updateTrackFavoriteStatus(track, isFavorite)
        }
    }

    fun addTrackToPlaylist(track: Track, playlistId: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            trackRepository.insertTrackToPlaylist(track, playlistId)
        }
    }
}