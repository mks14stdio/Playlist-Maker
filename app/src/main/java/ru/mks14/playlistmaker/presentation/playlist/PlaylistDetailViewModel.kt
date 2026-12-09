package ru.mks14.playlistmaker.presentation.playlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Playlist
import ru.mks14.playlistmaker.domain.model.Track

sealed interface DetailScreenState {
    object Loading : DetailScreenState
    data class Success(val playlist: Playlist) : DetailScreenState
    object NotFound : DetailScreenState
}


class PlaylistDetailViewModel(
    playlistId: Long,
    playlistsRepository: PlaylistsRepository,
    private val trackRepository: TrackRepository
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

    private val _currentTrack = MutableStateFlow<Track?>(null)
    val currentTrack: StateFlow<Track?> = _currentTrack

    fun onDeleteTrackClick(track: Track) {
        _currentTrack.update { track }
    }


    fun onDismissDeleteDialog() {
        _currentTrack.update { null }
    }

    fun onConfirmDeleteTrack() {
        val track = _currentTrack.value ?: return
        _currentTrack.value = null
        if (playlist.value !is DetailScreenState.Success) return

        viewModelScope.launch {
            try {
                trackRepository.deleteTrackFromPlaylist(
                    track.id,
                    (playlist.value as DetailScreenState.Success).playlist.id
                )
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
            }
        }
    }

}