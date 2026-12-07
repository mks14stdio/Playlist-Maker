package ru.mks14.playlistmaker.presentation.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Track

sealed interface FavoriteState {
    object Loading : FavoriteState
    data class Success(val tracks: List<Track>) : FavoriteState
    object Error : FavoriteState
}

class FavoriteViewModel(
    trackRepository: TrackRepository
) : ViewModel() {

    val tracks: StateFlow<FavoriteState> = trackRepository.getFavoriteTrack()
        .map<List<Track>, FavoriteState> { trackList ->
            FavoriteState.Success(trackList)
        }
        .catch { exception ->
            emit(FavoriteState.Error)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = FavoriteState.Loading
        )
}