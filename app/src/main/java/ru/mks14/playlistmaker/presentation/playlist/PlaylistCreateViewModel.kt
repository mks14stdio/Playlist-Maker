package ru.mks14.playlistmaker.presentation.playlist

import android.content.Context
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.mks14.playlistmaker.domain.api.PlaylistsRepository
import java.io.File

data class PlaylistDraft(
    val name: String = "",
    val description: String = "",
    val coverImageUri: String? = null
)

class PlaylistCreateViewModel(
    private val appContext: Context,
    private val playlistsRepository: PlaylistsRepository
) : ViewModel() {


    private val _draft = MutableStateFlow(PlaylistDraft())
    val draft: StateFlow<PlaylistDraft> = _draft

    fun updateName(name: String) = _draft.update { it.copy(name = name) }
    fun updateDescription(description: String) = _draft.update { it.copy(description = description) }
    fun updateCoverUri(coverImageUri: String?) {

        if (coverImageUri == null) {
            _draft.update { it.copy(coverImageUri = null) }
            return
        }

        val oldDraft = _draft.value.copy()

        viewModelScope.launch(Dispatchers.IO) {
            val sourceUri = coverImageUri.toUri()
            val fileName = "cover_${System.currentTimeMillis()}.jpg"
            val destFile = File(appContext.filesDir, fileName)

            try {
                appContext.contentResolver.openInputStream(sourceUri)?.use { inputStream ->
                    destFile.outputStream().use { outputStream ->
                        inputStream.copyTo(outputStream)
                    }
                }

                _draft.update { it.copy(coverImageUri = destFile.absolutePath) }

            } catch (_: Exception) {
                _draft.update { oldDraft }
            }
        }
    }


    private val _event = MutableSharedFlow<PlaylistCreateEvent>()
    val event = _event.asSharedFlow()

    private val _state = MutableStateFlow<PlaylistCreateState>(PlaylistCreateState.Initial)

    val valid: SharedFlow<Boolean> = combine(_state, _draft) { currentState, currentDraft ->
        currentDraft.name.isNotBlank() && (currentState is PlaylistCreateState.Initial)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = false
    )

    fun create() {
        val currentDraft = _draft.value
        if (currentDraft.name.isBlank() || _state.value is PlaylistCreateState.Process) return

        viewModelScope.launch(Dispatchers.IO) {
            _state.value = PlaylistCreateState.Process
            try {
                playlistsRepository.addNewPlaylist(
                    name = currentDraft.name.trim(),
                    description = currentDraft.description.trim(),
                    coverImageUri = currentDraft.coverImageUri
                )
                _event.emit(PlaylistCreateEvent.Success)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _event.emit(PlaylistCreateEvent.Fail)
            } finally {
                _state.value = PlaylistCreateState.Initial
            }
        }
    }

}

sealed interface PlaylistCreateState {
    object Initial : PlaylistCreateState
    object Process : PlaylistCreateState
}

sealed interface PlaylistCreateEvent {
    object Success : PlaylistCreateEvent
    object Fail : PlaylistCreateEvent
}