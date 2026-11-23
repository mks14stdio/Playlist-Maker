package ru.mks14.playlistmaker.presentation.playlist

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository

class PlaylistCreateViewModel(
    private val playlistsRepository: PlaylistsRepository
) : ViewModel() {

    private val _event = MutableSharedFlow<PlaylistCreateEvent>()
    val event = _event.asSharedFlow()

    private val _state = MutableStateFlow<PlaylistCreateState>(PlaylistCreateState.Initial)
    val state = _state.asStateFlow()

    fun create(name: String, description: String, coverImageUri: String?) {
        viewModelScope.launch(Dispatchers.IO) {
            _state.value = PlaylistCreateState.Proccess
            try {
                playlistsRepository.addNewPlaylist(name, description, coverImageUri)
                _event.emit(PlaylistCreateEvent.Success)
            } catch (e: Exception) {
                _event.emit(PlaylistCreateEvent.Fail)
            }
            _state.value = PlaylistCreateState.Initial
        }
    }

}

sealed interface PlaylistCreateState {
    object Initial : PlaylistCreateState
    object Proccess : PlaylistCreateState
}

sealed interface PlaylistCreateEvent {
    object Success : PlaylistCreateEvent
    object Fail : PlaylistCreateEvent
}