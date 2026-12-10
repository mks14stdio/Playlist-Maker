package ru.mks14.playlistmaker.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.mks14.playlistmaker.domain.api.SearchHistoryRepository
import ru.mks14.playlistmaker.domain.api.TrackRepository
import ru.mks14.playlistmaker.domain.model.Track
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration.Companion.milliseconds

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class EmptyResult(val query: String) : SearchState()
    object Fail : SearchState()
}

class SearchViewModel(
    private val trackRepository: TrackRepository,
    private val historyRepository: SearchHistoryRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query = _query.asStateFlow()

    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()
    val history: StateFlow<List<String>> = historyRepository.getHistory()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    init {
        viewModelScope.launch {
            @OptIn(FlowPreview::class)
            _query.debounce(1000.milliseconds)
                .distinctUntilChanged()
                .collectLatest {
                    if (it.isNotBlank()) {
                        performTracks(it)
                    } else {
                        _searchScreenState.value = SearchState.Initial
                    }
                }
        }
    }

    fun search() {
        viewModelScope.launch(Dispatchers.IO) {
            if (_query.value.isNotBlank())
                performTracks(_query.value)
        }
    }

    suspend fun performTracks(query: String) {
        if (_searchScreenState.value is SearchState.Searching) return

        withContext(Dispatchers.IO) {
            _searchScreenState.update { SearchState.Searching }
            try {
                val foundedTracks = trackRepository.searchTracks(query)
                historyRepository.addToHistory(query)

                if (foundedTracks.isNotEmpty()) {
                    _searchScreenState.update { SearchState.Success(foundedTracks) }
                } else {
                    _searchScreenState.update { SearchState.EmptyResult(query) }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                _searchScreenState.update { SearchState.Fail }
            }
        }
    }

    fun updateQuery(query: String) {
        _query.value = query
    }

    fun clearSearch() {
        _searchScreenState.value = SearchState.Initial
        updateQuery("")
    }

}