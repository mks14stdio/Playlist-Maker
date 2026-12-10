package ru.mks14.playlistmaker.presentation.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Track

sealed interface FavoriteState {
    object Loading : FavoriteState
    data class Success(val tracks: List<Track>) : FavoriteState
    object Error : FavoriteState
}

sealed interface FavoriteEvent {
    data class RemoveFromFavorite(val trackName: String) : FavoriteEvent
}

class FavoriteViewModel(
    private val trackRepository: TrackRepository
) : ViewModel() {

    private val _event = MutableSharedFlow<FavoriteEvent>()
    val event: SharedFlow<FavoriteEvent> = _event

    val tracks: StateFlow<FavoriteState> = trackRepository.getFavoriteTrack()
        .map<List<Track>, FavoriteState> { trackList ->
            FavoriteState.Success(trackList)
        }
        .catch { _ ->
            emit(FavoriteState.Error)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = FavoriteState.Loading
        )

    fun removeFromFavorite(track: Track) {
        viewModelScope.launch(Dispatchers.IO) {
            trackRepository.updateTrackFavoriteStatus(track, false)
            _event.emit(FavoriteEvent.RemoveFromFavorite(track.trackName))
        }
    }
}